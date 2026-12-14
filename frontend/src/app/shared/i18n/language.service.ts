import { Injectable, NgZone } from '@angular/core';
import { FA_PHRASES, FA_TRANSLATIONS } from './translations';

export type AppLanguage = 'en' | 'fa';

const STORAGE_KEY = 'heli-language';
const TRANSLATED_ATTRIBUTES = ['placeholder', 'title', 'aria-label'];

/**
 * Bilingual UI switch (English / Persian).
 *
 * The templates stay in English; when Persian is selected this service
 * translates the rendered text in place from the dictionary in
 * translations.ts and flips the whole page to RTL. A MutationObserver
 * keeps newly rendered rows, modals and messages translated, and the
 * original English text of every node is remembered so switching back
 * restores it exactly. Form values, codes and record data are never
 * touched — only visible labels, buttons, headings, table headers,
 * placeholders and messages that exist in the dictionary.
 */
@Injectable({ providedIn: 'root' })
export class LanguageService {
  language: AppLanguage = 'en';

  private observer: MutationObserver = null;
  private applying = false;
  private originalText = new WeakMap<Text, string>();
  private appliedText = new WeakMap<Text, string>();
  private originalAttributes = new WeakMap<Element, { [name: string]: string }>();
  private translationCache = new Map<string, string>();
  private pendingRoots: Element[] = [];
  private pendingTextNodes: Text[] = [];
  private flushScheduled = false;

  constructor(private zone: NgZone) { }

  init(): void {
    let saved: string = null;
    try {
      saved = localStorage.getItem(STORAGE_KEY);
    } catch (e) {
      saved = null;
    }
    this.language = saved === 'fa' ? 'fa' : 'en';
    this.apply();
  }

  /**
   * Native confirm dialog in the selected language. The DOM translator
   * cannot reach browser dialogs, so components route confirmations
   * through here instead of calling window.confirm directly.
   */
  confirm(message: string): boolean {
    return window.confirm(this.language === 'fa' ? this.translate(message) : message);
  }

  toggle(): void {
    this.setLanguage(this.language === 'fa' ? 'en' : 'fa');
  }

  setLanguage(language: AppLanguage): void {
    this.language = language;
    try {
      localStorage.setItem(STORAGE_KEY, language);
    } catch (e) {
      // Storage unavailable (private mode): the switch still works
      // for this session, it just will not be remembered.
    }
    this.apply();
  }

  private apply(): void {
    const fa = this.language === 'fa';
    document.documentElement.lang = fa ? 'fa' : 'en';
    document.documentElement.dir = fa ? 'rtl' : 'ltr';
    if (document.body) {
      document.body.classList.toggle('rtl', fa);
    }
    document.title = fa ? 'نگهداری و تعمیرات بالگرد' : 'Helicopter Maintenance';
    // Everything DOM-related runs outside the Angular zone: zone.js
    // patches MutationObserver, and translating inside the zone made
    // change detection and translation trigger each other in a loop
    // that froze the browser on the equipment list.
    this.zone.runOutsideAngular(() => {
      this.startObserver();
      if (document.body) {
        this.translateTree(document.body);
      }
    });
  }

  private startObserver(): void {
    if (this.observer || typeof MutationObserver === 'undefined' || !document.body) {
      return;
    }
    this.observer = new MutationObserver(mutations => {
      if (this.applying) {
        return;
      }
      // Batch everything Angular just rendered and translate it once.
      // Translating every added node separately made big lists (the
      // 800-row equipment table) quadratic and froze the browser.
      for (const mutation of mutations) {
        if (mutation.type === 'characterData') {
          const node = mutation.target as Text;
          if (node.nodeValue !== this.appliedText.get(node)) {
            this.pendingTextNodes.push(node);
          }
        } else {
          mutation.addedNodes.forEach(node => {
            if (node.nodeType === Node.TEXT_NODE) {
              this.pendingTextNodes.push(node as Text);
            } else if (node.nodeType === Node.ELEMENT_NODE) {
              this.pendingRoots.push(node as Element);
            }
          });
        }
      }
      this.scheduleFlush();
    });
    this.observer.observe(document.body, {
      childList: true,
      subtree: true,
      characterData: true
    });
  }

  private scheduleFlush(): void {
    if (this.flushScheduled) {
      return;
    }
    this.flushScheduled = true;
    const run = () => {
      this.flushScheduled = false;
      this.flushPending();
    };
    if (typeof requestAnimationFrame !== 'undefined') {
      requestAnimationFrame(run);
    } else {
      setTimeout(run, 0);
    }
  }

  private flushPending(): void {
    const roots = this.pendingRoots;
    const textNodes = this.pendingTextNodes;
    this.pendingRoots = [];
    this.pendingTextNodes = [];
    // Drop roots already covered by an ancestor root in the same batch.
    const topRoots = roots.filter(root =>
      !roots.some(other => other !== root && other.contains(root)));
    topRoots.forEach(root => {
      if (root.isConnected) {
        this.translateTree(root);
      }
    });
    textNodes.forEach(node => {
      if (node.isConnected && !topRoots.some(root => root.contains(node))) {
        this.translateTextNode(node);
      }
    });
  }

  private translateTree(root: Element): void {
    this.applying = true;
    try {
      const walker = document.createTreeWalker(root, NodeFilter.SHOW_TEXT, {
        acceptNode: (node: Node) => {
          const parent = node.parentElement;
          if (!parent || parent.closest('script, style, [data-no-translate]')) {
            return NodeFilter.FILTER_REJECT;
          }
          return node.nodeValue && node.nodeValue.trim()
            ? NodeFilter.FILTER_ACCEPT
            : NodeFilter.FILTER_REJECT;
        }
      } as any);
      const textNodes: Text[] = [];
      let current: Node;
      while ((current = walker.nextNode())) {
        textNodes.push(current as Text);
      }
      textNodes.forEach(node => this.translateTextNode(node, true));

      const elements: Element[] = [root];
      root.querySelectorAll('[placeholder], [title], [aria-label]')
        .forEach(el => elements.push(el));
      elements.forEach(el => this.translateAttributes(el));
    } finally {
      this.applying = false;
    }
  }

  private translateTextNode(node: Text, insideApply = false): void {
    if (!node.parentElement || node.parentElement.closest('script, style, [data-no-translate]')) {
      return;
    }
    const currentValue = node.nodeValue || '';
    let original = this.originalText.get(node);
    const lastApplied = this.appliedText.get(node);
    if (original === undefined || (currentValue !== lastApplied && currentValue !== original)) {
      // First sight of this node, or Angular wrote a fresh English
      // value into it: whatever is there now is the original.
      original = currentValue;
      this.originalText.set(node, original);
    }
    const next = this.language === 'fa' ? this.translate(original) : original;
    if (next !== currentValue) {
      if (!insideApply) {
        this.applying = true;
      }
      node.nodeValue = next;
      if (!insideApply) {
        this.applying = false;
      }
    }
    this.appliedText.set(node, next);
  }

  private translateAttributes(element: Element): void {
    if (element.closest && element.closest('[data-no-translate]')) {
      return;
    }
    let originals = this.originalAttributes.get(element);
    for (const name of TRANSLATED_ATTRIBUTES) {
      const value = element.getAttribute(name);
      if (!value) {
        continue;
      }
      if (!originals) {
        originals = {};
        this.originalAttributes.set(element, originals);
      }
      if (originals[name] === undefined) {
        originals[name] = value;
      }
      const next = this.language === 'fa' ? this.translate(originals[name]) : originals[name];
      if (next !== value) {
        element.setAttribute(name, next);
      }
    }
  }

  private translate(text: string): string {
    const leading = text.match(/^\s*/)[0];
    const trailing = text.match(/\s*$/)[0];
    const core = text.trim();
    if (!core) {
      return text;
    }
    const cached = this.translationCache.get(core);
    if (cached !== undefined) {
      return leading + cached + trailing;
    }
    let result = FA_TRANSLATIONS[core];
    if (!result) {
      result = core;
      // Phrase replacement is only for composite sentences. Codes,
      // serials, dates and single data words skip it entirely, which
      // keeps translating an 800-row table fast.
      if (/[A-Za-z]/.test(core) && core.indexOf(' ') !== -1) {
        for (const [phrase, replacement] of FA_PHRASES) {
          if (result.indexOf(phrase) !== -1) {
            result = result.split(phrase).join(replacement);
          }
        }
      }
    }
    this.translationCache.set(core, result);
    return leading + result + trailing;
  }
}
