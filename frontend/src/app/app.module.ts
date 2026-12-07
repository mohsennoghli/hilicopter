import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
import { RouterModule, Routes } from '@angular/router';

import { AuthGuard } from './auth/service/auth.guard';
import { AuthInterceptor } from './auth/service/auth.interceptor';
import { LoginComponent } from './auth/components/login/login.component';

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

/* Milestone 2 auth: /login is the only public route; every other route
   needs a stored JWT (AuthGuard). A logged-out user is sent to /login and
   brought back to the page they wanted after signing in. */
const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: '', component: UnitItemListComponent, canActivate: [AuthGuard] },
  { path: 'unit-items/:id/print', component: PrintFormsComponent, canActivate: [AuthGuard] },
  { path: 'unit-items/:id', component: UnitItemDetailComponent, canActivate: [AuthGuard] },
  { path: 'defects/new', component: DefectFormComponent, canActivate: [AuthGuard] },
  { path: 'defects/:id', component: DefectDetailComponent, canActivate: [AuthGuard] },
  { path: 'defects', component: DefectListComponent, canActivate: [AuthGuard] },
  { path: 'work-orders/new', component: WorkOrderFormComponent, canActivate: [AuthGuard] },
  { path: 'work-orders/:id', component: WorkOrderDetailComponent, canActivate: [AuthGuard] },
  { path: 'work-orders', component: WorkOrderListComponent, canActivate: [AuthGuard] },
  { path: 'activity-cards', component: ActivityCardListComponent, canActivate: [AuthGuard] },
  { path: 'directives', component: DirectiveListComponent, canActivate: [AuthGuard] },
  { path: 'test-records', component: TestRecordListComponent, canActivate: [AuthGuard] },
  { path: 'life-extensions', component: LifeExtensionListComponent, canActivate: [AuthGuard] },
  { path: 'references', component: ReferenceListComponent, canActivate: [AuthGuard] },
  { path: 'standard-failures', component: StandardFailureListComponent, canActivate: [AuthGuard] },
  { path: 'exploded-view-figures', component: ExplodedViewFigureListComponent, canActivate: [AuthGuard] },
  { path: 'inspection-items', component: InspectionItemListComponent, canActivate: [AuthGuard] },
  { path: 'inspection-templates', component: InspectionTemplateListComponent, canActivate: [AuthGuard] },
  { path: 'form-helps', component: FormHelpListComponent, canActivate: [AuthGuard] },
  { path: 'reports', component: ReportDashboardComponent, canActivate: [AuthGuard] },
  { path: 'inspection-records', component: InspectionRecordSearchComponent, canActivate: [AuthGuard] },
  { path: 'flight-records', component: FlightRecordSearchComponent, canActivate: [AuthGuard] },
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
    ReferenceFileViewerComponent,
    LoginComponent
  ],
  imports: [
    BrowserModule,
    HttpClientModule,
    FormsModule,
    RouterModule.forRoot(routes)
  ],
  providers: [
    { provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true }
  ],
  bootstrap: [AppComponent]
})
export class AppModule { }
