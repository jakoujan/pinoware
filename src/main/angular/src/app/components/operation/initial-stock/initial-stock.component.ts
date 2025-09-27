import { Component, OnInit, Inject } from '@angular/core';
import { UntypedFormBuilder } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { StockService } from 'src/app/services/stock.service';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ICurrentStockFilter } from 'src/app/filters/filter';
import { ICurrentStock } from 'src/app/interfaces/interfaces';

@Component({
  selector: 'app-initial-stock',
  templateUrl: './initial-stock.component.html',
  styleUrls: ['./initial-stock.component.scss']
})
export class InitialStockComponent implements OnInit {

  filter: ICurrentStockFilter = {
    entity: {
      productId: undefined,
      currentStock: 0,
      shortDescription: '',
      id: undefined
    },
    noStock: true,
    pageable: false,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }

  datasource: Array<ICurrentStock> = [];
  displayedColumns: string[] = ['shortDescription', 'currentStock'];
  constructor(private fb: UntypedFormBuilder, public dialogRef: MatDialogRef<InitialStockComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private stockService: StockService, private snack: MatSnackBar) { }

  ngOnInit(): void {
  }

  save() {
    const stocks: Array<ICurrentStock> = this.datasource.filter(s => {
      return (s.currentStock !== null && s.currentStock >= 0.01);
    });
    this.stockService.initializeStock(stocks).subscribe(response => {
      if (response.code === 0) {
        this.dialogRef.close();
      } else {
        this.snack.open('Ocurrio un error al procesar la petición: ' + response.message, 'Desechar');
      }
    });
  }

  close() {
    this.dialogRef.close();
  }

  public initialize() {
    this.stockService.initialize(this.filter).subscribe(response => {
      this.datasource = response.fields.data;

      if (this.datasource.length == 0) {
        this.snack.open('No hay productos sin inicializar', 'Desechar');
        this.dialogRef.close();
      }
    });
  }

  public checkStock(row: ICurrentStock): boolean {
    return row.currentStock === null;
  }

  public edit(row: ICurrentStock) {
    row.currentStock = 0;
  }

}
