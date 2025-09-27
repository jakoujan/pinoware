import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { SessionGuard } from 'src/app/guards/session.guard';
import { NavigationComponent } from '../common/navigation/navigation.component';
import { TicketReportComponent } from './ticket-report/ticket-report.component';

const routes: Routes = [
  {
    path: '', component: NavigationComponent,
    children: [
      { path: 'tickets', component: TicketReportComponent, data: { validate: false, module: 'ticketReport', id: 'ticketReport' }, canActivate: [SessionGuard] },
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ReportsRoutingModule { }
