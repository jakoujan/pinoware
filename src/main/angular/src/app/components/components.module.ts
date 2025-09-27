import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';

import { ComponentsRoutingModule } from './components-routing.module';
import { DashboardComponent } from './common/dashboard/dashboard.component';
import { NavigationComponent } from './common/navigation/navigation.component';
import { LayoutModule } from '@angular/cdk/layout';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatButtonModule } from '@angular/material/button';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatIconModule } from '@angular/material/icon';
import { MatGridListModule } from '@angular/material/grid-list';
import { MatListModule } from '@angular/material/list';
import { UsersComponent } from './modules/users/users.component';
import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';
import { MatSortModule } from '@angular/material/sort';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatCardModule } from '@angular/material/card';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { UserFormComponent } from './modules/user-form/user-form.component';
import { MatSelectModule } from '@angular/material/select';
import { MatRadioModule } from '@angular/material/radio';
import { MatExpansionModule } from '@angular/material/expansion';
import { MatSlideToggleModule } from '@angular/material/slide-toggle';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { CustomMatErrorComponent } from './common/ui/custom-mat-error/custom-mat-error.component';
import { MatMenuModule } from '@angular/material/menu';
import { MatSnackBarModule } from '@angular/material/snack-bar';
import { MatStepperModule } from '@angular/material/stepper';
import { ModulesPanelMenuComponent } from './common/modules-panel-menu/modules-panel-menu.component';
import { MatRippleModule, MatNativeDateModule, MAT_DATE_LOCALE } from '@angular/material/core';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { ConfigurationComponent } from './modules/configuration/configuration.component';
import { DirectivesModule } from '../directives/directives.module';
import { MatDialogModule } from '@angular/material/dialog';
import { MatTabsModule } from '@angular/material/tabs';
import { CompaniesComponent } from './modules/companies/companies.component';
import { CompanyFormComponent } from './modules/company-form/company-form.component';
import { VehiclesComponent } from './modules/vehicles/vehicles.component';
import { VehicleFormComponent } from './modules/vehicle-form/vehicle-form.component';
import { VehicleTypesComponent } from './modules/vehicle-types/vehicle-types.component';
import { VehicleTypeFormComponent } from './modules/vehicle-type-form/vehicle-type-form.component';
import { ProductsComponent } from './modules/products/products.component';
import { ProductFormComponent } from './modules/product-form/product-form.component';
import { HaulersComponent } from './modules/haulers/haulers.component';
import { HaulerFormComponent } from './modules/hauler-form/hauler-form.component';
import { TicketsComponent } from './operation/tickets/tickets.component';
import { PortsComponent } from './modules/ports/ports.component';
import { PortFormComponent } from './modules/port-form/port-form.component';
import { PipesModule } from "../pipes/pipes.module";
import { TicketFormComponent } from './operation/ticket-form/ticket-form.component';
import { NgxMatSelectSearchModule } from 'ngx-mat-select-search';
import { ScaleResumeComponent } from './common/ui/scale-resume/scale-resume.component';
import { TicketResumeComponent } from './common/ui/ticket-resume/ticket-resume.component';
import { WeightResumeComponent } from './common/ui/weight-resume/weight-resume.component';
import { CopyResumeComponent } from './common/ui/copy-resume/copy-resume.component';
import { MatSliderModule } from '@angular/material/slider';
import { TicketsMultipleComponent } from './operation/tickets-multiple/tickets-multiple.component';
import { TicketMultipleFormComponent } from './operation/ticket-multiple-form/ticket-multiple-form.component';
import { TicketViewerComponent } from './operation/ticket-viewer/ticket-viewer.component';
import { CamerasComponent } from './modules/cameras/cameras.component';
import { CameraFormComponent } from './modules/camera-form/camera-form.component';
import { ImagesFromCameraValidatorComponent } from './validators/images-from-camera-validator/images-from-camera-validator.component';
import { IndicatorComponent } from './common/ui/indicator/indicator.component';
import { IndicatorContainerComponent } from './common/ui/indicator-container/indicator-container.component';
import { PaymentMethodsComponent } from './modules/payment-methods/payment-methods.component';
import { PaymentMethodFormComponent } from './modules/payment-method-form/payment-method-form.component';
import { FormsComponent } from './modules/forms/forms.component';
import { FormFormComponent } from './modules/form-form/form-form.component';
import { PaymentsValidatorComponent } from './common/ui/payments-validator/payments-validator.component';
import { StockComponent } from './operation/stock/stock.component';
import { StockAdjustmentComponent } from './operation/stock-adjustment/stock-adjustment.component';
import { InitialStockComponent } from './operation/initial-stock/initial-stock.component';
import { StockRecordComponent } from './operation/stock-record/stock-record.component';
import { PaymentCashAdministrationComponent } from './operation/payment-cash-administration/payment-cash-administration.component';
import { CashMovementFormComponent } from './operation/cash-movement-form/cash-movement-form.component';
import { CashRegisterFormComponent } from './operation/cash-register-form/cash-register-form.component';
import { CashRegisterClosingComponent } from './operation/cash-register-closing/cash-register-closing.component';
import { StockTransferComponent } from './operation/stock-transfer/stock-transfer.component';
import { TruckScaleTicketComponent } from './operation/truck-scale-ticket/truck-scale-ticket.component';
import { FloorScaleTicketComponent } from './operation/floor-scale-ticket/floor-scale-ticket.component';
import { ProductCountComponent } from './common/ui/form/product-count/product-count.component';

@NgModule({
  declarations: [
    DashboardComponent,
    NavigationComponent,
    UsersComponent,
    UserFormComponent,
    CustomMatErrorComponent,
    ModulesPanelMenuComponent,
    ConfigurationComponent,
    CompaniesComponent,
    CompanyFormComponent,
    VehiclesComponent,
    VehicleFormComponent,
    VehicleTypesComponent,
    VehicleTypeFormComponent,
    ProductsComponent,
    ProductFormComponent,
    HaulersComponent,
    HaulerFormComponent,
    TicketsComponent,
    PortsComponent,
    PortFormComponent,
    TicketFormComponent,
    ScaleResumeComponent,
    TicketResumeComponent,
    WeightResumeComponent,
    CopyResumeComponent,
    TicketsMultipleComponent,
    TicketMultipleFormComponent,
    TicketViewerComponent,
    CamerasComponent,
    CameraFormComponent,
    ImagesFromCameraValidatorComponent,
    IndicatorComponent,
    IndicatorContainerComponent,
    PaymentMethodsComponent,
    PaymentMethodFormComponent,
    FormsComponent,
    FormFormComponent,
    PaymentsValidatorComponent,
    StockComponent,
    StockAdjustmentComponent,
    InitialStockComponent,
    StockRecordComponent,
    PaymentCashAdministrationComponent,
    CashMovementFormComponent,
    CashRegisterFormComponent,
    CashRegisterClosingComponent,
    StockTransferComponent,
    TruckScaleTicketComponent,
    FloorScaleTicketComponent,
    ProductCountComponent
  ],
  imports: [
    CommonModule,
    ComponentsRoutingModule,
    LayoutModule,
    MatToolbarModule,
    MatButtonModule,
    MatSidenavModule,
    MatIconModule,
    MatListModule,
    MatTableModule,
    MatPaginatorModule,
    MatSortModule,
    MatFormFieldModule,
    MatInputModule,
    MatCardModule,
    MatProgressSpinnerModule,
    FormsModule,
    MatSelectModule,
    MatRadioModule,
    ReactiveFormsModule,
    MatExpansionModule,
    MatSlideToggleModule,
    MatCheckboxModule,
    MatMenuModule,
    MatSnackBarModule,
    MatStepperModule,
    MatRippleModule,
    MatDatepickerModule,
    MatNativeDateModule,
    MatDialogModule,
    DirectivesModule,
    MatTabsModule,
    PipesModule,
    MatGridListModule,
    NgxMatSelectSearchModule,
    MatSliderModule
  ],
  providers: [
    { provide: MAT_DATE_LOCALE, useValue: 'es-MX' },
  ]
})
export class ComponentsModule { }
