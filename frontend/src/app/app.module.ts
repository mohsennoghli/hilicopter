import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { RouterModule, Routes } from '@angular/router';

import { AppComponent } from './app.component';
import { UnitItemListComponent } from './unit-item-list/unit-item-list.component';
import { UnitItemDetailComponent } from './unit-item-detail/unit-item-detail.component';
import { DefectListComponent } from './defect-list/defect-list.component';
import { DefectFormComponent } from './defect-form/defect-form.component';
import { DefectDetailComponent } from './defect-detail/defect-detail.component';
import { WorkOrderListComponent } from './work-order-list/work-order-list.component';
import { WorkOrderFormComponent } from './work-order-form/work-order-form.component';
import { WorkOrderDetailComponent } from './work-order-detail/work-order-detail.component';
import { PrintFormsComponent } from './print-forms/print-forms.component';
import { ActivityCardListComponent } from './activity-card-list/activity-card-list.component';
import { DirectiveListComponent } from './directive-list/directive-list.component';
import { TestRecordListComponent } from './test-record-list/test-record-list.component';
import { LifeExtensionListComponent } from './life-extension-list/life-extension-list.component';
import { ReferenceListComponent } from './reference-list/reference-list.component';
import { InspectionItemListComponent } from './inspection-item-list/inspection-item-list.component';
import { InspectionTemplateListComponent } from './inspection-template-list/inspection-template-list.component';
import { InspectionRecordSearchComponent } from './inspection-record-search/inspection-record-search.component';
import { FlightRecordSearchComponent } from './flight-record-search/flight-record-search.component';
import { PaginationComponent } from './pagination/pagination.component';

const routes: Routes = [
  { path: '', component: UnitItemListComponent },
  { path: 'unit-items/:id/print', component: PrintFormsComponent },
  { path: 'unit-items/:id', component: UnitItemDetailComponent },
  { path: 'defects/new', component: DefectFormComponent },
  { path: 'defects/:id', component: DefectDetailComponent },
  { path: 'defects', component: DefectListComponent },
  { path: 'work-orders/new', component: WorkOrderFormComponent },
  { path: 'work-orders/:id', component: WorkOrderDetailComponent },
  { path: 'work-orders', component: WorkOrderListComponent },
  { path: 'activity-cards', component: ActivityCardListComponent },
  { path: 'directives', component: DirectiveListComponent },
  { path: 'test-records', component: TestRecordListComponent },
  { path: 'life-extensions', component: LifeExtensionListComponent },
  { path: 'references', component: ReferenceListComponent },
  { path: 'inspection-items', component: InspectionItemListComponent },
  { path: 'inspection-templates', component: InspectionTemplateListComponent },
  { path: 'inspection-records', component: InspectionRecordSearchComponent },
  { path: 'flight-records', component: FlightRecordSearchComponent },
  { path: '**', redirectTo: '' }
];

@NgModule({
  declarations: [
    AppComponent,
    UnitItemListComponent,
    UnitItemDetailComponent,
    DefectListComponent,
    DefectFormComponent,
    DefectDetailComponent,
    WorkOrderListComponent,
    WorkOrderFormComponent,
    WorkOrderDetailComponent,
    PrintFormsComponent,
    ActivityCardListComponent,
    DirectiveListComponent,
    TestRecordListComponent,
    LifeExtensionListComponent,
    ReferenceListComponent,
    InspectionItemListComponent,
    InspectionTemplateListComponent,
    InspectionRecordSearchComponent,
    FlightRecordSearchComponent,
    PaginationComponent
  ],
  imports: [
    BrowserModule,
    HttpClientModule,
    FormsModule,
    RouterModule.forRoot(routes)
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
