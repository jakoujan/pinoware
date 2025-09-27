import { AfterViewInit, ChangeDetectorRef, Component, OnDestroy, OnInit } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { PageEvent } from '@angular/material/paginator';
import { MatSnackBar } from '@angular/material/snack-bar';
import * as moment from 'moment';
import { ICashMovementFilter } from 'src/app/filters/filter';
import { ICashMovement, ICashMovementType, ICashMovementView, IPaymentMethod, IUser } from 'src/app/interfaces/interfaces';
import { CashMovementsService } from 'src/app/services/cash-movements.service';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { NavigationService } from 'src/app/services/navigation.service';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../../modules/base-component/base-component.component';
import { CashMovementFormComponent } from '../cash-movement-form/cash-movement-form.component';
import { CashRegisterClosingComponent } from '../cash-register-closing/cash-register-closing.component';

@Component({
  selector: 'app-payment-cash-administration',
  templateUrl: './payment-cash-administration.component.html',
  styleUrls: ['./payment-cash-administration.component.scss']
})
export class PaymentCashAdministrationComponent extends BaseComponent
  implements AfterViewInit, OnInit, OnDestroy {
  /** Columns displayed in the table. Columns IDs can be added, removed, or reordered. */
  displayedColumns = [
    "id",
    "movementDate",
    "user",
    "movementType",
    "paymentMethod",
    "concept",
    "amount"
  ];
  users: Array<IUser> = [];
  types: Array<ICashMovementType> = [];
  methods: Array<IPaymentMethod> = [];
  filters = {
    company: undefined,
  };
  filter: ICashMovementFilter = {
    entity: {
      id: undefined,
      user: undefined,
      userId: undefined,
      movementType: undefined,
      movementTypeId: undefined,
      amount: undefined,
      movementDate: undefined,
      paymentMethod: undefined,
      paymentMethodId: undefined,
      concept: undefined,
      active: true
    },
    pageable: true,
    open: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20,
  };
  movements: Array<ICashMovementView> = [];
  records: number = 0;
  constructor(
    private cashMovementsService: CashMovementsService,
    private changeDetectorRefs: ChangeDetectorRef,
    private dialog: MatDialog,
    private snackBar: MatSnackBar,
    protected navigationService: NavigationService,
    private catalogService: CatalogsService,
    private confirmationDialogService: ConfirmationDialogService
  ) {
    super(navigationService);
  }
  ngOnDestroy(): void {
    super.destroy();
  }

  ngOnInit() {
    this.filter.startDate = moment().startOf("week").toDate();
    this.filter.endDate = moment().endOf("week").toDate();
    this.catalogService.users().subscribe((users) => (this.users = users));
    this.catalogService.paymentMethods().subscribe(methods => this.methods = methods);
    this.catalogService.cashMovementTypes().subscribe(types => this.types = types);
    this.setFilter();
  }

  ngAfterViewInit() { }

  public setFilter() {
    this.cashMovementsService.filter(this.filter).subscribe((response) => {
      this.movements = response.fields.data;
      this.records = response.fields.count;
      this.changeDetectorRefs.detectChanges();
    });
  }

  public cleanFilter() {
    this.filter = {
      entity: {
        id: undefined,
        user: undefined,
        userId: undefined,
        movementType: undefined,
        movementTypeId: undefined,
        amount: undefined,
        movementDate: undefined,
        paymentMethod: undefined,
        paymentMethodId: undefined,
        concept: undefined,
        active: true
      },
      pageable: true,
      open: true,
      startDate: undefined,
      endDate: undefined,
      hidden: false,
      page: 0,
      rows: 20,
    };
    this.setFilter();
  }

  public pageChangeEvent(event: PageEvent) {
    this.filter.rows = event.pageSize;
    this.filter.page = event.pageIndex;
    this.setFilter();
  }

  toggleSearchBar() {
    this.filter.hidden = !this.filter.hidden;
  }

  public addRow() {
    const entity: ICashMovement = {
      id: undefined,
      amount: undefined,
      movementDate: undefined,
      concept: undefined,
      active: undefined,
      movementType: undefined,
      paymentMethod: undefined,
      user: undefined,
    };
    this.showForm(entity);
  }

  public showForm(entity: ICashMovement) {
    this.dialog.open(CashMovementFormComponent, {
      width: '600px',
      disableClose: true,
      data: { entity: entity }
    }).afterClosed().subscribe(entity => {
      if (entity) {
        this.cashMovementsService.save(entity).subscribe(response => {
          this.setFilter();
        });
      }
    });
  }

  delete(entity: ICashMovement): void {
    const dialogRef = this.confirmationDialogService.showConfirmationDialog('¿Desea eliminar el registro?', '300px', 'Aceptar', 'Cancelar');
    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.cashMovementsService.delete(entity).subscribe(response => {
          const snacBarRef = this.snackBar.open(response.message, 'Deshacer', {
            duration: 3000
          });
          this.setFilter();

          snacBarRef.onAction().subscribe(() => {
            this.cashMovementsService.save(entity).subscribe(response => {
              this.setFilter();
            });
          });
        });

      }
    });
  }

  public exportData() {
    this.cashMovementsService.export(this.filter).subscribe((response) => {
      const file = response.fields.file;
      this.save(
        "goliath-reporte-movimientos-caja.xlsx",
        file,
        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
      );
    });
  }

  private save(name, data, type) {
    let anchor = document.createElement("a");
    anchor.href = "data:" + type + ";base64," + data;
    anchor.download = name;
    anchor.title = name;
    anchor.click();
  }

  public cashRegisterClosing() {
    this.dialog.open(CashRegisterClosingComponent, {
      width: '1200px',
      disableClose: true
    });
  }
}