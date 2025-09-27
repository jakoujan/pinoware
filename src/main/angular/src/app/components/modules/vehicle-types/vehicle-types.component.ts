import { AfterViewInit, Component, OnInit, ViewChild, ChangeDetectorRef, OnDestroy } from '@angular/core';
import { MatPaginator, PageEvent } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTable } from '@angular/material/table';
import { VehicleTypesDataSource } from './vehicle-types-datasource';
import { IVehicleType } from 'src/app/interfaces/vehicle-type';
import { VehicleTypeService } from 'src/app/services/vehicle-type.service';
import { IVehicleTypeFilter } from "src/app/filters/vehicle-type-filter";
import { MatDialog } from '@angular/material/dialog';
import { VehicleTypeFormComponent } from '../vehicle-type-form/vehicle-type-form.component';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../base-component/base-component.component';
import { NavigationService } from 'src/app/services/navigation.service';
@Component({
  selector: 'app-vehicle-types',
  templateUrl: './vehicle-types.component.html',
  styleUrls: ['./vehicle-types.component.scss']
})
export class VehicleTypesComponent extends BaseComponent implements AfterViewInit, OnInit, OnDestroy {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @ViewChild(MatTable) table: MatTable<IVehicleType>;
  dataSource: VehicleTypesDataSource;
  /** Columns displayed in the table. Columns IDs can be added, removed, or reordered. */
  displayedColumns = ['description', 'actions', 'price'];
  filter: IVehicleTypeFilter = {
    entity: {
      id: undefined,
      description: undefined,
      price: undefined,
      active: undefined,
    },
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }
  constructor(
    private vehicleTypeService: VehicleTypeService,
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
    this.vehicleTypeService.filter(this.filter).subscribe(response => {
      this.dataSource = new VehicleTypesDataSource();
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
      price: undefined,
      active: undefined,
    }
  }

  public addRow() {
    const entity: IVehicleType = {
      id: undefined,
      description: undefined,
      price: undefined,
      active: undefined,
    }
    this.showForm(entity);
  }

  public showForm(entity: IVehicleType) {
    const dialogRef = this.dialog.open(VehicleTypeFormComponent, {
      width: '600px',
      disableClose: true,
      data: { entity: entity }
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.vehicleTypeService.save(result.entity).subscribe(response => {
          this.setFilter();
        });
      }
    });
  }

  delete(entity: IVehicleType): void {
    const dialogRef = this.confirmationDialogService.showConfirmationDialog('¿Desea eliminar el registro?', '300px', 'Aceptar', 'Cancelar');
    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.vehicleTypeService.delete(entity).subscribe(response => {
          const snacBarRef = this.snackBar.open(response.message, 'Deshacer', {
            duration: 3000
          });
          this.setFilter();

          snacBarRef.onAction().subscribe(() => {
            this.vehicleTypeService.save(entity).subscribe(response => {
              this.setFilter();
            });
          });
        });

      }
    });
  }
}
