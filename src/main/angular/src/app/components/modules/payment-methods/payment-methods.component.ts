import { AfterViewInit, Component, OnInit, OnDestroy } from '@angular/core';
import { PaymentMethodService } from 'src/app/services/payment-method.service';
import { IPaymentMethodFilter } from "src/app/filters/payment-method-filter";
import { MatDialog } from '@angular/material/dialog';
import { PaymentMethodFormComponent } from '../payment-method-form/payment-method-form.component';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../base-component/base-component.component';
import { NavigationService } from 'src/app/services/navigation.service';
import { IPaymentMethod } from 'src/app/interfaces/interfaces';

@Component({
  selector: 'app-payment-methods',
  templateUrl: './payment-methods.component.html',
  styleUrls: ['./payment-methods.component.scss']
})
export class PaymentMethodsComponent extends BaseComponent implements AfterViewInit, OnInit, OnDestroy {
  filter: IPaymentMethodFilter = {
    entity: {
      id: undefined,
      paymentMethod: undefined
    },
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }

  paymentMethods: Array<IPaymentMethod> = [];
  constructor(
    private portService: PaymentMethodService,
    private dialog: MatDialog,
    private snackBar: MatSnackBar,
    private confirmationDialogService: ConfirmationDialogService,
    protected navigationService: NavigationService) {
    super(navigationService);
  }
  ngOnDestroy(): void {
    super.destroy();
  }

  ngOnInit() {
    this.setFilter();

  }

  ngAfterViewInit() {
  }

  public setFilter() {
    this.portService.filter(this.filter).subscribe(response => {
      this.paymentMethods = response.fields.data;
    });
  }

  toggleSearchBar() {
    this.filter.hidden = !this.filter.hidden;
    this.filter.entity = {
      id: undefined,
      paymentMethod: undefined
    }
  }

  public addRow() {
    const entity: IPaymentMethod = {
      id: undefined,
      paymentMethod: undefined
    }
    this.showForm(entity);
  }

  public showForm(entity: IPaymentMethod) {
    const dialogRef = this.dialog.open(PaymentMethodFormComponent, {
      width: '600px',
      disableClose: true,
      data: { entity: entity }
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.portService.save(result.entity).subscribe(response => {
          this.setFilter();
        });
      }
    });
  }

  delete(entity: IPaymentMethod): void {
    const dialogRef = this.confirmationDialogService.showConfirmationDialog('¿Desea eliminar el registro?', '300px', 'Aceptar', 'Cancelar');
    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.portService.delete(entity).subscribe(response => {
          const snacBarRef = this.snackBar.open(response.message, 'Deshacer', {
            duration: 3000
          });
          this.setFilter();

          snacBarRef.onAction().subscribe(() => {
            this.portService.save(entity).subscribe(response => {
              this.setFilter();
            });
          });
        });

      }
    });
  }

}
