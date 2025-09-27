import { AfterViewInit, Component, OnInit, ViewChild, ChangeDetectorRef, OnDestroy } from '@angular/core';
import { MatPaginator, PageEvent } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTable } from '@angular/material/table';
import { ProductsDataSource } from './products-datasource';
import { ProductService } from 'src/app/services/product.service';
import { IProductFilter } from "src/app/filters/product-filter";
import { MatDialog } from '@angular/material/dialog';
import { ProductFormComponent } from '../product-form/product-form.component';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../base-component/base-component.component';
import { NavigationService } from 'src/app/services/navigation.service';
import { IProduct } from 'src/app/interfaces/interfaces';
@Component({
  selector: 'app-products',
  templateUrl: './products.component.html',
  styleUrls: ['./products.component.scss']
})
export class ProductsComponent extends BaseComponent implements AfterViewInit, OnInit, OnDestroy {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @ViewChild(MatTable) table: MatTable<IProduct>;
  dataSource: ProductsDataSource;
  /** Columns displayed in the table. Columns IDs can be added, removed, or reordered. */
  displayedColumns = ['shortDescription', 'actions', 'largeDescription', 'salePrice', 'purchasePrice'];
  filter: IProductFilter = {
    entity: {
      id: undefined,
      shortDescription: undefined,
      largeDescription: undefined,
      observations: undefined,
      active: undefined,
      purchasePrice: undefined,
      salePrice: undefined
    },
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }
  constructor(
    private productService: ProductService,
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
    this.productService.filter(this.filter).subscribe(response => {
      this.dataSource = new ProductsDataSource();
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
      shortDescription: undefined,
      largeDescription: undefined,
      observations: undefined,
      active: undefined,
      purchasePrice: undefined,
      salePrice: undefined
    }
  }

  public addRow() {
    const entity: IProduct = {
      id: undefined,
      shortDescription: undefined,
      largeDescription: undefined,
      observations: undefined,
      active: undefined,
      purchasePrice: undefined,
      salePrice: undefined
    }
    this.showForm(entity);
  }

  public showForm(entity: IProduct) {
    const dialogRef = this.dialog.open(ProductFormComponent, {
      width: '600px',
      disableClose: true,
      data: { entity: entity }
    });

    dialogRef.afterClosed().subscribe(product => {
      if (product) {
        this.productService.save(product).subscribe(response => {
          this.setFilter();
        });
      }
    });
  }

  delete(entity: IProduct): void {
    const dialogRef = this.confirmationDialogService.showConfirmationDialog('¿Desea eliminar el registro?', '300px', 'Aceptar', 'Cancelar');
    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.productService.delete(entity).subscribe(response => {
          const snacBarRef = this.snackBar.open(response.message, 'Deshacer', {
            duration: 3000
          });
          this.setFilter();

          snacBarRef.onAction().subscribe(() => {
            this.productService.save(entity).subscribe(response => {
              this.setFilter();
            });
          });
        });

      }
    });
  }
}
