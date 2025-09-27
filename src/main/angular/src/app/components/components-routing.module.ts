import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { DashboardComponent } from './common/dashboard/dashboard.component';
import { NavigationComponent } from './common/navigation/navigation.component';
import { UsersComponent } from './modules/users/users.component';
import { ConfigurationComponent } from './modules/configuration/configuration.component';
import { SessionGuard } from '../guards/session.guard';
import { CompaniesComponent } from './modules/companies/companies.component';
import { VehiclesComponent } from './modules/vehicles/vehicles.component';
import { VehicleTypesComponent } from './modules/vehicle-types/vehicle-types.component';
import { ProductsComponent } from './modules/products/products.component';
import { HaulersComponent } from './modules/haulers/haulers.component';
import { TicketsComponent } from './operation/tickets/tickets.component';
import { PortsComponent } from './modules/ports/ports.component';
import { TicketFormComponent } from './operation/ticket-form/ticket-form.component';
import { TicketsMultipleComponent } from './operation/tickets-multiple/tickets-multiple.component';
import { TicketMultipleFormComponent } from './operation/ticket-multiple-form/ticket-multiple-form.component';
import { CamerasComponent } from './modules/cameras/cameras.component';
import { PaymentMethodsComponent } from './modules/payment-methods/payment-methods.component';
import { FormsComponent } from './modules/forms/forms.component';
import { StockComponent } from './operation/stock/stock.component';
import { PaymentCashAdministrationComponent } from './operation/payment-cash-administration/payment-cash-administration.component';


const routes: Routes = [
  {
    path: '', component: NavigationComponent,
    children: [
      { path: 'dashboard', component: DashboardComponent, data: { validate: false, module: 'dashboard', id: 'dashboard' }, canActivate: [SessionGuard] },
      { path: 'users', component: UsersComponent, data: { validate: true, module: 'administration', id: 'users' }, canActivate: [SessionGuard] },
      { path: 'configuration', component: ConfigurationComponent, data: { validate: true, module: 'administration', id: 'configuration' }, canActivate: [SessionGuard] },
      { path: 'companies', component: CompaniesComponent, data: { validate: true, module: 'administration', id: 'companies' }, canActivate: [SessionGuard] },
      { path: 'vehicles', component: VehiclesComponent, data: { validate: true, module: 'administration', id: 'vehicles' }, canActivate: [SessionGuard] },
      { path: 'vehicles/types', component: VehicleTypesComponent, data: { validate: true, module: 'administration', id: 'vehicleType' }, canActivate: [SessionGuard] },
      { path: 'ports', component: PortsComponent, data: { validate: true, module: 'administration', id: 'ports' }, canActivate: [SessionGuard] },
      { path: 'products', component: ProductsComponent, data: { validate: true, module: 'administration', id: 'products' }, canActivate: [SessionGuard] },
      { path: 'haulers', component: HaulersComponent, data: { validate: true, module: 'administration', id: 'haulers' }, canActivate: [SessionGuard] },
      { path: 'tickets', component: TicketsComponent, data: { validate: true, module: 'operation', id: 'tickets' }, canActivate: [SessionGuard] },
      { path: 'ticket', component: TicketFormComponent, data: { validate: false, module: 'operation', id: 'ticket' }, canActivate: [SessionGuard] },
      { path: 'tickets/multiples', component: TicketsMultipleComponent, data: { validate: true, module: 'operation', id: 'tickets-multiple' }, canActivate: [SessionGuard] },
      { path: 'ticket/multiple', component: TicketMultipleFormComponent, data: { validate: false, module: 'operation', id: 'ticket-multiple' }, canActivate: [SessionGuard] },
      { path: 'cameras', component: CamerasComponent, data: { validate: true, module: 'administration', id: 'cameras' }, canActivate: [SessionGuard] },
      { path: 'payment/methods', component: PaymentMethodsComponent, data: { validate: true, module: 'administration', id: 'payment-methods' }, canActivate: [SessionGuard] },
      { path: 'forms', component: FormsComponent, data: { validate: true, module: 'administration', id: 'forms' }, canActivate: [SessionGuard] },
      { path: 'stock', component: StockComponent, data: { validate: true, module: 'operation', id: 'stock' }, canActivate: [SessionGuard] },
      { path: 'payment-cash-administration', component: PaymentCashAdministrationComponent, data: { validate: true, module: 'operation', id: 'payment-cash-administration' }, canActivate: [SessionGuard] },
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ComponentsRoutingModule { }
