import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { ActivityCard } from '../../../program/model/program.model';
import { ProgramService } from '../../../program/service/program.service';
import { WorkOrderDetail, WorkOrderTaskLine, WorkOrderTaskLineRequest } from '../../model/work-order.model';
import { WorkOrderService } from '../../service/work-order.service';
import { LanguageService } from '../../../shared/i18n/language.service';

@Component({
  selector: 'app-work-order-detail',
  templateUrl: './work-order-detail.component.html',
  styleUrls: ['./work-order-detail.component.css']
})
export class WorkOrderDetailComponent implements OnInit {
  detail: WorkOrderDetail | null = null;
  loading = false;
  error = '';
  notice = '';
  shopName = '';

  activityCards: ActivityCard[] = [];
  taskLineStatuses = ['PENDING', 'IN_PROGRESS', 'COMPLETED', 'NOT_APPLICABLE', 'DEFERRED'];

  /** True while the add/edit task-line form is open as a modal dialog. */
  taskLineModalOpen = false;
  /** The line being edited, or null while adding a new line. */
  editingTaskLine: WorkOrderTaskLine | null = null;
  /** Save error of the task-line form; shown inside the modal only. */
  taskLineError = '';
  taskLineForm: WorkOrderTaskLineRequest = { sequence: 1, status: 'PENDING' };

  constructor(private language: LanguageService, private route: ActivatedRoute, private workOrderService: WorkOrderService,
              private programService: ProgramService) { }

  ngOnInit(): void {
    this.load();
    this.programService.getActivityCards().subscribe(list => this.activityCards = list);
  }

  load(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.loading = true;
    this.workOrderService.getWorkOrderDetail(id).subscribe(
      d => { this.detail = d; this.shopName = d.workOrder.shop || ''; this.loading = false; },
      () => { this.error = 'Failed to load work order.'; this.loading = false; }
    );
  }

  get w() { return this.detail ? this.detail.workOrder : null; }

  /** Task lines are frozen once the order is finished, verified or cancelled. */
  get taskLinesEditable(): boolean {
    return !!this.w && ['COMPLETED', 'VERIFIED', 'CANCELLED'].indexOf(this.w.status) === -1;
  }

  sendToShop(): void {
    this.error = ''; this.notice = '';
    this.workOrderService.sendWorkOrderToShop(this.w.id, this.shopName).subscribe(
      () => { this.notice = 'Work order sent to shop "' + this.shopName + '" (OPEN).'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to send to shop.'; }
    );
  }

  startAddTaskLine(): void {
    const nextSeq = this.detail && this.detail.taskLines.length
      ? Math.max.apply(null, this.detail.taskLines.map(t => t.sequence || 0)) + 1 : 1;
    this.editingTaskLine = null;
    this.taskLineForm = { sequence: nextSeq, status: 'PENDING' };
    this.taskLineError = '';
    this.taskLineModalOpen = true;
  }

  startEditTaskLine(line: WorkOrderTaskLine): void {
    this.editingTaskLine = line;
    this.taskLineForm = {
      activityCardId: line.activityCardId || undefined,
      sequence: line.sequence,
      taskNumber: line.taskNumber,
      ataChapter: line.ataChapter,
      description: line.description,
      reference: line.reference,
      estManHours: line.estManHours,
      status: line.status
    };
    this.taskLineError = '';
    this.taskLineModalOpen = true;
  }

  cancelTaskLine(): void {
    this.taskLineModalOpen = false;
    this.editingTaskLine = null;
    this.taskLineError = '';
  }

  /** While adding, picking a task card fills the line from the card. */
  onTaskCardChange(): void {
    if (this.editingTaskLine || this.taskLineForm.activityCardId == null) { return; }
    const card = this.activityCards.find(c => c.id === this.taskLineForm.activityCardId);
    if (!card) { return; }
    this.taskLineForm.taskNumber = card.taskNumber;
    this.taskLineForm.ataChapter = card.ataChapter;
    this.taskLineForm.description = card.description;
    this.taskLineForm.reference = card.reference;
    this.taskLineForm.estManHours = card.estManHours;
  }

  saveTaskLine(): void {
    this.taskLineError = '';
    const payload: WorkOrderTaskLineRequest = {
      activityCardId: this.taskLineForm.activityCardId || undefined,
      sequence: this.taskLineForm.sequence,
      taskNumber: this.taskLineForm.taskNumber || undefined,
      ataChapter: this.taskLineForm.ataChapter || undefined,
      description: this.taskLineForm.description || undefined,
      reference: this.taskLineForm.reference || undefined,
      estManHours: this.taskLineForm.estManHours,
      status: this.taskLineForm.status
    };
    if (this.editingTaskLine) {
      this.workOrderService.updateTaskLine(this.w.id, this.editingTaskLine.id, payload).subscribe(
        () => { this.notice = 'Task line updated.'; this.taskLineModalOpen = false; this.load(); },
        err => { this.taskLineError = (err && err.error && err.error.message) || 'Failed to save task line.'; }
      );
    } else {
      this.workOrderService.addTaskLine(this.w.id, payload).subscribe(
        () => { this.notice = 'Task line added.'; this.taskLineModalOpen = false; this.load(); },
        err => { this.taskLineError = (err && err.error && err.error.message) || 'Failed to save task line.'; }
      );
    }
  }

  deleteTaskLine(line: WorkOrderTaskLine): void {
    if (!this.language.confirm('Delete task line #' + line.sequence + ' (' + (line.taskNumber || line.description || '') + ')?')) { return; }
    this.error = ''; this.notice = '';
    this.workOrderService.deleteTaskLine(this.w.id, line.id).subscribe(
      () => { this.notice = 'Task line deleted.'; this.load(); },
      err => { this.error = (err && err.error && err.error.message) || 'Failed to delete task line.'; }
    );
  }
}
