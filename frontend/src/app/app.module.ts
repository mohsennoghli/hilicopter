import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { RouterModule, Routes } from '@angular/router';

import { AppIconComponent } from './shared/components/app-icon/app-icon.component';
import { AppComponent } from './app.component';
import { UnitItemListComponent } from './unit-item/components/unit-item-list/unit-item-list.component';
import { UnitItemDetailComponent } from './unit-item/components/unit-item-detail/unit-item-detail.component';
import { DefectListComponent } from './defect/components/defect-list/defect-list.component';
import { DefectFormComponent } from './defect/components/defect-form/defect-form.component';
import { DefectDetailComponent } from './defect/components/defect-detail/defect-detail.component';
import { WorkOrderListComponent } from './work-order/components/work-order-list/work-order-list.component';
import { WorkOrderFormComponent } from './work-order/components/work-order-form/work-order-form.component';
import { WorkOrderDetailComponent } from './work-order/components/work-order-detail/work-order-detail.component';
import { PrintFormsComponent } from './unit-item/components/print-forms/print-forms.component';
import { ActivityCardListComponent } from './program/components/activity-card-list/activity-card-list.component';
import { DirectiveListComponent } from './program/components/directive-list/directive-list.component';
import { TestRecordListComponent } from './work-order/components/test-record-list/test-record-list.component';
import { LifeExtensionListComponent } from './component/components/life-extension-list/life-extension-list.component';
import { AircraftTypeBankComponent } from './component/components/aircraft-type-bank/aircraft-type-bank.component';
import { ReferenceListComponent } from './program/components/reference-list/reference-list.component';
import { StandardFailureListComponent } from './program/components/standard-failure-list/standard-failure-list.component';
import { ExplodedViewFigureListComponent } from './program/components/exploded-view-figure-list/exploded-view-figure-list.component';
import { InspectionItemListComponent } from './program/components/inspection-item-list/inspection-item-list.component';
import { InspectionTemplateListComponent } from './program/components/inspection-template-list/inspection-template-list.component';
import { InspectionRecordSearchComponent } from './program/components/inspection-record-search/inspection-record-search.component';
import { FlightRecordSearchComponent } from './flight/components/flight-record-search/flight-record-search.component';
import { HelpButtonComponent } from './help/components/help-button/help-button.component';
import { FormHelpListComponent } from './help/components/form-help-list/form-help-list.component';
import { ReportDashboardComponent } from './report/components/report-dashboard/report-dashboard.component';
import { PaginationComponent } from './shared/components/pagination/pagination.component';
import { ReferenceFileViewerComponent } from './shared/components/reference-file-viewer/reference-file-viewer.component';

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
  { path: 'aircraft-types', component: AircraftTypeBankComponent },
  { path: 'directives', component: DirectiveListComponent },
  { path: 'test-records', component: TestRecordListComponent },
  { path: 'life-extensions', component: LifeExtensionListComponent },
  { path: 'references', component: ReferenceListComponent },
  { path: 'standard-failures', component: StandardFailureListComponent },
  { path: 'exploded-view-figures', component: ExplodedViewFigureListComponent },
  { path: 'inspection-items', component: InspectionItemListComponent },
  { path: 'inspection-templates', component: InspectionTemplateListComponent },
  { path: 'form-helps', component: FormHelpListComponent },
  { path: 'reports', component: ReportDashboardComponent },
  { path: 'inspection-records', component: InspectionRecordSearchComponent },
  { path: 'flight-records', component: FlightRecordSearchComponent },
  { path: '**', redirectTo: '' }
];

@NgModule({
  declarations: [
    AppComponent,
    AppIconComponent,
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
    AircraftTypeBankComponent,
    ReferenceListComponent,
    StandardFailureListComponent,
    ExplodedViewFigureListComponent,
    InspectionItemListComponent,
    InspectionTemplateListComponent,
    InspectionRecordSearchComponent,
    FlightRecordSearchComponent,
    HelpButtonComponent,
    FormHelpListComponent,
    ReportDashboardComponent,
    PaginationComponent,
    ReferenceFileViewerComponent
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
