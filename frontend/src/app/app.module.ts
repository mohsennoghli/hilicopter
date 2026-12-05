import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { RouterModule, Routes } from '@angular/router';

import { AppComponent } from './app.component';
import { UnitItemListComponent } from './unit-item-list/unit-item-list.component';
import { UnitItemDetailComponent } from './unit-item-detail/unit-item-detail.component';
import { DefectListComponent } from './defect-list/defect-list.component';
import { WorkOrderListComponent } from './work-order-list/work-order-list.component';
import { PrintFormsComponent } from './print-forms/print-forms.component';

const routes: Routes = [
  { path: '', component: UnitItemListComponent },
  { path: 'unit-items/:id/print', component: PrintFormsComponent },
  { path: 'unit-items/:id', component: UnitItemDetailComponent },
  { path: 'defects', component: DefectListComponent },
  { path: 'work-orders', component: WorkOrderListComponent },
  { path: '**', redirectTo: '' }
];

@NgModule({
  declarations: [
    AppComponent,
    UnitItemListComponent,
    UnitItemDetailComponent,
    DefectListComponent,
    WorkOrderListComponent,
    PrintFormsComponent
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
