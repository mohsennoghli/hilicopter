import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { TestRecord, WorkOrder, WorkOrderDetail, WorkOrderRequest, WorkOrderTaskLine, WorkOrderTaskLineRequest } from '../model/work-order.model';

/**
 * WorkOrder service: backend calls for work orders.
 */
@Injectable({ providedIn: 'root' })
export class WorkOrderService {
  private base = '/api';

  constructor(private http: HttpClient) { }

  getWorkOrders(assetId?: number): Observable<WorkOrder[]> {
    let params = new HttpParams();
    if (assetId != null) { params = params.set('assetId', String(assetId)); }
    return this.http.get<WorkOrder[]>(`${this.base}/work-orders`, { params });
  }

  getWorkOrderDetail(id: number): Observable<WorkOrderDetail> {
    return this.http.get<WorkOrderDetail>(`${this.base}/work-orders/${id}/detail`);
  }

  createWorkOrder(w: WorkOrderRequest): Observable<WorkOrder> {
    return this.http.post<WorkOrder>(`${this.base}/work-orders`, w);
  }

/** Automatic work-order generation (Wave 3): generate a DRAFT work order
 *  from a due -16 program. Get-or-create — when the program already has
 *  an open work order, that order is returned and nothing is duplicated. */
  generateForProgram(programId: number): Observable<WorkOrder> {
    return this.http.post<WorkOrder>(`${this.base}/work-orders/from-program/${programId}`, {});
  }

/** Phase D (CH-24): "send to shop" — record the shop and move a DRAFT work order to OPEN. */

  sendWorkOrderToShop(id: number, shop: string): Observable<WorkOrder> {
    return this.http.post<WorkOrder>(`${this.base}/work-orders/${id}/send-to-shop`, { shop });
  }

  addTaskLine(id: number, line: WorkOrderTaskLineRequest): Observable<WorkOrderTaskLine> {
    return this.http.post<WorkOrderTaskLine>(`${this.base}/work-orders/${id}/task-lines`, line);
  }

  updateTaskLine(id: number, lineId: number, line: Partial<WorkOrderTaskLineRequest>): Observable<WorkOrderTaskLine> {
    return this.http.patch<WorkOrderTaskLine>(`${this.base}/work-orders/${id}/task-lines/${lineId}`, line);
  }

  deleteTaskLine(id: number, lineId: number): Observable<void> {
    return this.http.delete<void>(`${this.base}/work-orders/${id}/task-lines/${lineId}`);
  }

  getTestRecords(workOrderId?: number): Observable<TestRecord[]> {
    let params = new HttpParams();
    if (workOrderId != null) { params = params.set('workOrderId', String(workOrderId)); }
    return this.http.get<TestRecord[]>(`${this.base}/test-records`, { params });
  }

  createTestRecord(t: Partial<TestRecord>): Observable<TestRecord> {
    return this.http.post<TestRecord>(`${this.base}/test-records`, t);
  }
}
