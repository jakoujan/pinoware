import { AfterViewInit, Component, OnInit, ViewChild, ChangeDetectorRef, OnDestroy } from '@angular/core';
import { MatPaginator, PageEvent } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTable } from '@angular/material/table';
import { CompaniesDataSource } from './companies-datasource';
import { ICompany } from 'src/app/interfaces/company';
import { CompanyService } from 'src/app/services/company.service';
import { ICompanyFilter } from "src/app/filters/company-filter";
import { MatDialog } from '@angular/material/dialog';
import { CompanyFormComponent } from '../company-form/company-form.component';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../base-component/base-component.component';
import { NavigationService } from 'src/app/services/navigation.service';
@Component({
  selector: 'app-companies',
  templateUrl: './companies.component.html',
  styleUrls: ['./companies.component.scss']
})
export class CompaniesComponent extends BaseComponent implements AfterViewInit, OnInit, OnDestroy {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @ViewChild(MatTable) table: MatTable<ICompany>;
  dataSource: CompaniesDataSource;
  /** Columns displayed in the table. Columns IDs can be added, removed, or reordered. */
  displayedColumns = ['category', 'actions', 'name', 'email', 'taxId', 'contact'];
  filter: ICompanyFilter = {
    entity: {
      id: undefined,
      category: undefined,
      name: undefined,
      telephone: undefined,
      email: undefined,
      taxId: undefined,
      address: undefined,
      settlement: undefined,
      city: undefined,
      postalCode: undefined,
      state: undefined,
      country: undefined,
      contact: undefined,
      active: undefined

    },
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }
  constructor(
    private companyService: CompanyService,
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
    this.companyService.filter(this.filter).subscribe(response => {
      this.dataSource = new CompaniesDataSource();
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
      category: undefined,
      name: undefined,
      telephone: undefined,
      email: undefined,
      taxId: undefined,
      address: undefined,
      settlement: undefined,
      city: undefined,
      postalCode: undefined,
      state: undefined,
      country: undefined,
      contact: undefined,
      active: undefined
    }
  }

  public addRow() {
    const entity: ICompany = {
      id: undefined,
      category: undefined,
      name: undefined,
      telephone: undefined,
      email: undefined,
      taxId: undefined,
      address: undefined,
      settlement: undefined,
      city: undefined,
      postalCode: undefined,
      state: undefined,
      country: undefined,
      contact: undefined,
      active: undefined
    }
    this.showForm(entity);
  }

  public showForm(entity: ICompany) {
    const dialogRef = this.dialog.open(CompanyFormComponent, {
      width: '600px',
      disableClose: true,
      data: { entity: entity }
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.companyService.save(result.entity).subscribe(response => {
          this.setFilter();
        });
      }
    });
  }

  delete(entity: ICompany): void {
    const dialogRef = this.confirmationDialogService.showConfirmationDialog('¿Desea eliminar el registro?', '300px', 'Aceptar', 'Cancelar');
    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.companyService.delete(entity).subscribe(response => {
          const snacBarRef = this.snackBar.open(response.message, 'Deshacer', {
            duration: 3000
          });
          this.setFilter();

          snacBarRef.onAction().subscribe(() => {
            this.companyService.save(entity).subscribe(response => {
              this.setFilter();
            });
          });
        });

      }
    });
  }
}
