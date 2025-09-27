import { Component, OnInit, Inject } from '@angular/core';
import { UntypedFormGroup, UntypedFormBuilder, Validators } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { onlyNumber } from 'src/app/helpers/validation-helpers';
import { StockService } from 'src/app/services/stock.service';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ICurrentStock } from 'src/app/interfaces/interfaces';

@Component({
  selector: 'app-stock-adjustment',
  templateUrl: './stock-adjustment.component.html',
  styleUrls: ['./stock-adjustment.component.scss']
})
export class StockAdjustmentComponent implements OnInit {

  form: UntypedFormGroup;
  currentStock: ICurrentStock;

  constructor(public dialogRef: MatDialogRef<StockAdjustmentComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private formBuilder: UntypedFormBuilder,
    private stockService: StockService, private snack: MatSnackBar) { }

  ngOnInit(): void {
    this.currentStock = this.data.entity;

    this.form = this.formBuilder.group({
      shortDescription: [this.currentStock.shortDescription],
      currentStock: [this.currentStock.currentStock],
      updatedStock: [],
      diference: [0],
      sumatory: [false],
      quantity: [0, Validators.compose([Validators.required, onlyNumber, Validators.min(0)])]
    })
  }

  public updateStock() {
    const quantity = parseFloat(this.form.controls.quantity.value);
    let currentStock = 0;
    if (this.form.controls.sumatory.value) {
      currentStock = parseFloat(this.form.controls.currentStock.value);
      currentStock = currentStock + quantity;
    } else {
      currentStock = quantity;
    }
    this.form.controls.updatedStock.setValue(currentStock);
    this.form.controls.diference.setValue(currentStock - parseFloat(this.form.controls.currentStock.value));
  }

  public close() {
    this.dialogRef.close(-1);
  }

  public save() {
    this.currentStock.currentStock = this.form.controls.updatedStock.value;
    this.stockService.save(this.currentStock).subscribe(response => {
      if (response.code === 0) {
        this.dialogRef.close(response.code);
      } else {
        this.snack.open('Ocurrio un error al actualizar el stock: ' + response.message, 'Desechar');
      }
    });
  }

}
