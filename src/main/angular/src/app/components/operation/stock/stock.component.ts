import { Component, OnInit, ViewChild, ChangeDetectorRef, OnDestroy } from '@angular/core';
import { NavigationService } from 'src/app/services/navigation.service';
import { BaseComponent } from '../../modules/base-component/base-component.component';
import { MatDialog } from '@angular/material/dialog';
import { InitialStockComponent } from '../initial-stock/initial-stock.component';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTable } from '@angular/material/table';
import { StocksDataSource } from './stocks-datasource';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { StockService } from 'src/app/services/stock.service';
import { StockAdjustmentComponent } from '../stock-adjustment/stock-adjustment.component';
import { ICurrentStockFilter } from 'src/app/filters/filter';
import { ICurrentStock } from 'src/app/interfaces/interfaces';
import { StockRecordComponent } from '../stock-record/stock-record.component';
import { StockTransferComponent } from '../stock-transfer/stock-transfer.component';
@Component({
  selector: 'app-stock',
  templateUrl: './stock.component.html',
  styleUrls: ['./stock.component.scss']
})
export class StockComponent extends BaseComponent implements OnInit {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @ViewChild(MatTable) table: MatTable<ICurrentStock>;
  dataSource: StocksDataSource;
  /** Columns displayed in the table. Columns IDs can be added, removed, or reordered. */
  displayedColumns = ['shortDescription', 'actions', 'currentStock'];
  filter: ICurrentStockFilter = {
    entity: {
      productId: undefined,
      currentStock: 0,
      shortDescription: '',
      id: undefined
    },
    noStock: false,
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }
  constructor(private changeDetectorRefs: ChangeDetectorRef,
    private dialog: MatDialog,
    protected navigationService: NavigationService,
    private stockService: StockService) {
    super(navigationService);
  }

  public ngOnInit(): void {
    this.setFilter();
  }

  public initialStock() {
    this.dialog.open(InitialStockComponent, {
      width: '1280px',
      disableClose: true
    }).afterClosed().subscribe(result => {
      this.setFilter();
    });
  }

  public toggleSearchBar() {
    this.filter.hidden = !this.filter.hidden;
    this.filter.entity = {
      productId: undefined,
      currentStock: 0,
      shortDescription: '',
      id: undefined
    }
  }

  public setFilter() {
    this.stockService.filter(this.filter).subscribe(response => {
      this.dataSource = new StocksDataSource(response.fields.data.filter((cs: ICurrentStock) => {
        return cs ? cs.currentStock !== null : false;
      }));
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;
      this.dataSource.count = response.fields.count;
      this.table.dataSource = this.dataSource;
      this.changeDetectorRefs.detectChanges();
    });
  }

  public showForm(entity: ICurrentStock) {
    this.dialog.open(StockAdjustmentComponent, {
      width: '680px',
      disableClose: true,
      data: { entity: entity }
    }).afterClosed().subscribe(result => {
      this.setFilter();
    });
  }

  public showTransferForm(entity: ICurrentStock) {
    this.dialog.open(StockTransferComponent, {
      width: '680px',
      disableClose: true,
      data: { entity: entity }
    }).afterClosed().subscribe(result => {
      this.setFilter();
    });
  }

  public delete(entity: ICurrentStock) {

  }

  public pageChangeEvent(event: any) {
    this.filter.rows = event.pageSize;
    this.filter.page = event.pageIndex;
    this.setFilter();
  }

  public records(entity: ICurrentStock) {
    this.dialog.open(StockRecordComponent, {
      width: '880px',
      disableClose: true,
      data: { entity: entity }
    });
  }

  export() {
    this.stockService.export(this.filter).subscribe((response) => {
      const file = response.fields.file;
      this.save(
        "goliath-reporte-stock.xlsx",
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

}
