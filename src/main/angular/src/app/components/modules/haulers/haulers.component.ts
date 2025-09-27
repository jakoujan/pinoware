import { AfterViewInit, Component, OnInit, ViewChild, ChangeDetectorRef, OnDestroy } from '@angular/core';
import { MatPaginator, PageEvent } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTable } from '@angular/material/table';
import { HaulersDataSource } from './haulers-datasource';
import { IHauler } from 'src/app/interfaces/hauler';
import { HaulerService } from 'src/app/services/hauler.service';
import { IHaulerFilter } from "src/app/filters/hauler-filter";
import { MatDialog } from '@angular/material/dialog';
import { HaulerFormComponent } from '../hauler-form/hauler-form.component';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../base-component/base-component.component';
import { NavigationService } from 'src/app/services/navigation.service';
@Component({
  selector: 'app-haulers',
  templateUrl: './haulers.component.html',
  styleUrls: ['./haulers.component.scss']
})
export class HaulersComponent extends BaseComponent implements AfterViewInit, OnInit, OnDestroy {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @ViewChild(MatTable) table: MatTable<IHauler>;
  dataSource: HaulersDataSource;
  /** Columns displayed in the table. Columns IDs can be added, removed, or reordered. */
  displayedColumns = ['name', 'actions', 'description'];
  filter: IHaulerFilter = {
    entity: {
      id: undefined,
      name: undefined,
      description: undefined,
      active: undefined, 
      editable: undefined
    },
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }
  constructor(
    private haulerService: HaulerService,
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
    this.haulerService.filter(this.filter).subscribe(response => {
      this.dataSource = new HaulersDataSource();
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
      name: undefined,
      description: undefined,
      active: undefined, 
      editable: undefined
    }
  }

  public addRow() {
    const entity: IHauler = {
      id: undefined,
      name: undefined,
      description: undefined,
      active: undefined, 
      editable: undefined
    }
    this.showForm(entity);
  }

  public showForm(entity: IHauler) {
    const dialogRef = this.dialog.open(HaulerFormComponent, {
      width: '600px',
      disableClose: true,
      data: { entity: entity }
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.haulerService.save(result.entity).subscribe(response => {
          this.setFilter();
        });
      }
    });
  }

  delete(entity: IHauler): void {
    const dialogRef = this.confirmationDialogService.showConfirmationDialog('¿Desea eliminar el registro?', '300px', 'Aceptar', 'Cancelar');
    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.haulerService.delete(entity).subscribe(response => {
          const snacBarRef = this.snackBar.open(response.message, 'Deshacer', {
            duration: 3000
          });
          this.setFilter();

          snacBarRef.onAction().subscribe(() => {
            this.haulerService.save(entity).subscribe(response => {
              this.setFilter();
            });
          });
        });

      }
    });
  }
}
