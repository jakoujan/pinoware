import { ChangeDetectorRef, Component, Inject, OnInit } from '@angular/core';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { TRANSACTIONS } from 'src/app/catalogs/catalogs';
import { IStockMovementDetailFilter } from 'src/app/filters/filter';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { ICurrentStock, IStock, IStockMovementDetail, Item, IUser } from 'src/app/interfaces/interfaces';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { StockService } from 'src/app/services/stock.service';

@Component({
  selector: 'app-stock-record',
  templateUrl: './stock-record.component.html',
  styleUrls: ['./stock-record.component.scss']
})
export class StockRecordComponent implements OnInit {

  currentStock: ICurrentStock;
  movements: Array<IStockMovementDetail> = [];
  records: number = 0;
  users: Array<IUser> = [];
  images: Array<String> = [];
  transactions: Array<Item> = TRANSACTIONS;
  showEvidence: boolean = false;
  filter: IStockMovementDetailFilter = {
    entity: {
      id: undefined,
      name: undefined,
      userId: undefined,
      ticketId: undefined,
      currentStock: undefined,
      quantity: undefined,
      movementType: undefined,
      movementDate: undefined,
      stockId: undefined,
      imageNumber: undefined
    },
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }

  displayedColumns: string[] = ['movementDate', 'ticket', 'currentStock', 'quantity', 'movementType', 'user', 'evidence'];

  constructor(public dialogRef: MatDialogRef<StockRecordComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private stockService: StockService, private changeDetectorRefs: ChangeDetectorRef,
    private catalogService: CatalogsService) { }

  ngOnInit(): void {
    this.catalogService.users().subscribe(users => this.users = users);
    this.currentStock = this.data.entity;
    this.filter.entity.stockId = this.currentStock.id;
    this.setFilter();
  }

  public setFilter() {
    this.stockService.movements(this.filter).subscribe(response => {
      this.movements = response.fields.data
      this.records = response.fields.count;
      this.changeDetectorRefs.detectChanges();
    });

  }

  public cleanFilter() {
    this.filter = {
      entity: {
        id: undefined,
        name: undefined,
        userId: undefined,
        ticketId: undefined,
        currentStock: undefined,
        quantity: undefined,
        movementType: undefined,
        movementDate: undefined,
        stockId: this.currentStock.id,
        imageNumber: undefined
      },
      pageable: true,
      startDate: undefined,
      endDate: undefined,
      hidden: false,
      page: 0,
      rows: 20,
    };
    this.setFilter();
  }

  public pageChangeEvent(event: any) {
    this.filter.rows = event.pageSize;
    this.filter.page = event.pageIndex;
    this.setFilter();
  }

  export() {
    this.stockService.exportDetail(this.filter).subscribe((response) => {
      const file = response.fields.file;
      this.save(
        "golitah-reporte-stock_detalles.xlsx",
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

  close() {
    this.dialogRef.close();
  }

  public showEvidences(movement: IStockMovementDetail) {
    this.stockService.evidence(movement.id).subscribe((response) => {
      this.showEvidence = true;
      this.images = response.fields.images;
    });
  }

  public closeImages() {
    this.showEvidence = false;
  }

}
