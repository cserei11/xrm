import {NgModule} from '@angular/core';
import {RouterModule, Routes} from '@angular/router';
import {PartnerListComponent} from './components/partner-list/partner-list.component';
import {PartnerFormComponent} from './components/partner-form/partner-form.component';
import {PartnerDetailComponent} from './components/partner-detail/partner-detail.component';
import {ReportComponent} from './components/report/report.component';

const routes: Routes = [
  {path: '', redirectTo: '/partners', pathMatch: 'full'},

  {path: 'partners', component: PartnerListComponent},
  {path: 'partners/new', component: PartnerFormComponent},
  {path: 'partners/edit/:id', component: PartnerFormComponent},
  {path: 'partners/:id', component: PartnerDetailComponent},
  {path: 'report', component: ReportComponent},
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule {
}
