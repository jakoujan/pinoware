import { AfterViewInit, Component, OnInit, ViewChild, ChangeDetectorRef, OnDestroy } from '@angular/core';
import { MatPaginator, PageEvent } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTable } from '@angular/material/table';
import { VehiclesDataSource } from './vehicles-datasource';
import { IVehicle } from 'src/app/interfaces/vehicle';
import { VehicleService } from 'src/app/services/vehicle.service';
import { IVehicleFilter } from "src/app/filters/vehicle-filter";
import { MatDialog } from '@angular/material/dialog';
import { VehicleFormComponent } from '../vehicle-form/vehicle-form.component';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../base-component/base-component.component';
import { NavigationService } from 'src/app/services/navigation.service';
@Component({
  selector: 'app-vehicles',
  templateUrl: './vehicles.component.html',
  styleUrls: ['./vehicles.component.scss']
})
export class VehiclesComponent extends BaseComponent implements AfterViewInit, OnInit, OnDestroy {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @ViewChild(MatTable) table: MatTable<IVehicle>;
  dataSource: VehiclesDataSource;
  /** Columns displayed in the table. Columns IDs can be added, removed, or reordered. */
  displayedColumns = ['vehicleType', 'actions', 'description', 'driver', 'plates', 'weight'];
  filter: IVehicleFilter = {
    entity: {
      id: undefined,
      description: undefined,
      plates: undefined,
      driver: undefined,
      observations: undefined,
      active: undefined,
      weight: undefined,
      vehicleType: undefined
    },
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }
  constructor(
    private vehicleService: VehicleService,
    private changeDetectorRefs: ChangeDetectorRef,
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
    this.vehicleService.filter(this.filter).subscribe(response => {
      this.dataSource = new VehiclesDataSource();
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;
      this.dataSource.data = response.fields.data;
      this.dataSource.count = response.fields.count;
      this.table.dataSource = this.dataSource;
      this.changeDetectorRefs.detectChanges();
    })
  }

  public pageChangeEvent(event: PageEvent) {
    this.filter.rows = event.pageSize;
    this.filter.page = event.pageIndex;
    this.setFilter();
  }

  toggleSearchBar() {
    this.filter.hidden = !this.filter.hidden;
    this.filter.entity = {
      id: undefined,
      description: undefined,
      plates: undefined,
      driver: undefined,
      observations: undefined,
      active: undefined,
      weight: undefined,
      vehicleType: undefined
    }
  }

  public addRow() {
    const entity: IVehicle = {
      id: undefined,
      description: undefined,
      plates: undefined,
      driver: undefined,
      observations: undefined,
      active: true,
      weight: 0.00,
      vehicleType: undefined
    }
    this.showForm(entity);
  }

  public showForm(entity: IVehicle) {
    const dialogRef = this.dialog.open(VehicleFormComponent, {
      width: '600px',
      disableClose: true,
      data: { entity: entity }
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.vehicleService.save(result.entity).subscribe(response => {
          this.setFilter();
        });
      }
    });
  }

  delete(entity: IVehicle): void {
    const dialogRef = this.confirmationDialogService.showConfirmationDialog('¿Desea eliminar el registro?', '300px', 'Aceptar', 'Cancelar');
    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.vehicleService.delete(entity).subscribe(response => {
          const snacBarRef = this.snackBar.open(response.message, 'Deshacer', {
            duration: 3000
          });
          this.setFilter();

          snacBarRef.onAction().subscribe(() => {
            this.vehicleService.save(entity).subscribe(response => {
              this.setFilter();
            });
          });
        });

      }
    });
  }
}
