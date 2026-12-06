import { Component, EventEmitter, Input, OnChanges, Output, SimpleChanges } from '@angular/core';
import { DomSanitizer, SafeResourceUrl, SafeUrl } from '@angular/platform-browser';

import { Reference } from '../../../program/model/program.model';
import { ProgramService } from '../../../program/service/program.service';

/** What the stored file turned out to be, after checking its first bytes. */
type ViewKind = 'loading' | 'image' | 'pdf' | 'text' | 'error';

/**
 * In-app viewer for a reference file. The stored bytes are fetched as a
 * blob and their magic bytes decide how they render: a real PDF opens in
 * an embed, a real JPEG/PNG in an img, anything else (e.g. the V15 text
 * placeholders, which are ASCII served as application/pdf) shows the
 * decoded text with a download link instead of a broken PDF page, and a
 * failed download shows an error instead of a blank tab.
 */
@Component({
  selector: 'app-reference-file-viewer',
  templateUrl: './reference-file-viewer.component.html',
  styleUrls: ['./reference-file-viewer.component.css']
})
export class ReferenceFileViewerComponent implements OnChanges {
  @Input() reference: Reference | null = null;
  @Output() closed = new EventEmitter<void>();

  kind: ViewKind = 'loading';
  /** Data URL of the file, for the img / PDF embed. */
  safeUrl: SafeResourceUrl | null = null;
  /** Download URL for the plain-text fallback. */
  downloadUrl: SafeUrl | null = null;
  /** Decoded text when the stored content is not a PDF or image. */
  textContent = '';
  error = '';

  constructor(private programService: ProgramService, private sanitizer: DomSanitizer) { }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes.reference && this.reference) {
      this.load(this.reference);
    }
  }

  close(): void {
    this.closed.emit();
  }

  private load(r: Reference): void {
    this.kind = 'loading';
    this.safeUrl = null;
    this.downloadUrl = null;
    this.textContent = '';
    this.error = '';
    this.programService.downloadReferenceFile(r.id).subscribe(
      blob => this.inspect(blob),
      () => { this.kind = 'error'; this.error = 'Failed to load file.'; }
    );
  }

  private inspect(blob: Blob): void {
    if (!blob || blob.size === 0) {
      this.kind = 'error';
      this.error = 'The stored file is empty.';
      return;
    }
    const headReader = new FileReader();
    headReader.onload = () => {
      const bytes = new Uint8Array(headReader.result as ArrayBuffer);
      const kind = this.detectKind(bytes);
      if (kind === 'pdf' || kind === 'image') {
        this.readAsDataUrl(blob, kind);
      } else {
        this.readAsText(blob);
      }
    };
    headReader.onerror = () => { this.kind = 'error'; this.error = 'Failed to read file.'; };
    headReader.readAsArrayBuffer(blob.slice(0, 8));
  }

  private readAsDataUrl(blob: Blob, kind: 'pdf' | 'image'): void {
    const reader = new FileReader();
    reader.onload = () => {
      this.safeUrl = this.sanitizer.bypassSecurityTrustResourceUrl(reader.result as string);
      this.kind = kind;
    };
    reader.onerror = () => { this.kind = 'error'; this.error = 'Failed to read file.'; };
    reader.readAsDataURL(blob);
  }

  private readAsText(blob: Blob): void {
    const reader = new FileReader();
    reader.onload = () => {
      this.textContent = reader.result as string;
      this.downloadUrl = this.sanitizer.bypassSecurityTrustUrl(
        URL.createObjectURL(new Blob([this.textContent], { type: 'text/plain' })));
      this.kind = 'text';
    };
    reader.onerror = () => { this.kind = 'error'; this.error = 'Failed to read file.'; };
    reader.readAsText(blob);
  }

  /** Magic bytes: '%PDF-' for PDF, FF D8 FF for JPEG, 89 'PNG' for PNG. */
  private detectKind(bytes: Uint8Array): 'pdf' | 'image' | 'other' {
    if (bytes.length >= 5 && bytes[0] === 0x25 && bytes[1] === 0x50 && bytes[2] === 0x44
      && bytes[3] === 0x46 && bytes[4] === 0x2D) {
      return 'pdf';
    }
    if (bytes.length >= 3 && bytes[0] === 0xFF && bytes[1] === 0xD8 && bytes[2] === 0xFF) {
      return 'image';
    }
    if (bytes.length >= 8 && bytes[0] === 0x89 && bytes[1] === 0x50 && bytes[2] === 0x4E && bytes[3] === 0x47) {
      return 'image';
    }
    return 'other';
  }
}
