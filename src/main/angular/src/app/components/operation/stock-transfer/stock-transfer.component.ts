import { Component, Inject, OnInit } from '@angular/core';
import { UntypedFormBuilder, UntypedFormControl, UntypedFormGroup, Validators } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { StockService } from 'src/app/services/stock.service';
import { ICurrentStock, IPort, IProduct, IStock, IStockTransfer } from "src/app/interfaces/interfaces";
import { onlyNumber } from 'src/app/helpers/validation-helpers';
import { MatSnackBar } from '@angular/material/snack-bar';
import { environment } from 'src/environments/environment';
import { Observable, Subscription } from 'rxjs';
import { RxStompService } from '@stomp/ng2-stompjs';
import { Message } from '@stomp/stompjs';

@Component({
  selector: 'app-stock-transfer',
  templateUrl: './stock-transfer.component.html',
  styleUrls: ['./stock-transfer.component.scss']
})
export class StockTransferComponent implements OnInit {

  form: UntypedFormGroup;
  currentStock: ICurrentStock;
  toStock: IStock;
  products: Array<IProduct> = [];
  ports: Array<IPort> = [];
  subscribed: boolean = false;
  subscription: Subscription;
  filters = {
    product: new UntypedFormControl(),
  }

  constructor(private formBuilder: UntypedFormBuilder, public dialogRef: MatDialogRef<StockTransferComponent>, private snackBar: MatSnackBar,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private stockService: StockService, private catalogService: CatalogsService,
    private rxStompService: RxStompService) { }

  ngOnInit(): void {
    this.currentStock = this.data.entity;
    this.catalogService.products(true).subscribe((products: Array<IProduct>) => {
      this.products = products.filter((product) => {
        return product.id !== this.currentStock.productId;
      });
    });
    this.catalogService.ports().subscribe(ports => this.ports = ports);
    this.form = this.formBuilder.group({
      toProduct: [this.currentStock.shortDescription],
      fromCurrentStock: [this.currentStock.currentStock],
      quantity: [{ value: undefined, disabled: true }, Validators.compose([Validators.required, onlyNumber, Validators.min(0), Validators.max(this.currentStock.currentStock)])],
      fromUpdatedStock: [undefined],
      toCurrentStock: [undefined],
      toUpdatedStock: [undefined],
      port: [{ value: undefined, disabled: true }]
    });

    this.form.get('toProduct').valueChanges.subscribe((value: IProduct) => {
      this.stockService.get(value.id).subscribe((stock: IStock) => {
        if (stock) {
          this.form.get('toCurrentStock').setValue(stock.currentStock);
          this.toStock = stock;
          this.form.get('quantity').enable();
          this.form.get('port').enable();
        } else {
          this.snackBar.open("Producto sin stock, favor de incializarlo primero", "Descartar", {
            duration: 5000
          });
          this.form.get('quantity').disable();
          this.form.get('port').disable();
        }
      });
    });

    this.form.get('quantity').valueChanges.subscribe((quantity: number) => {
      if (quantity) {
        let currentStock = +this.currentStock.currentStock;
        let fromUpdatedStock = +currentStock - +quantity;
        let toUpdatedStock = +this.toStock.currentStock + +quantity;
        this.form.get('fromUpdatedStock').setValue(fromUpdatedStock);
        this.form.get('toUpdatedStock').setValue(toUpdatedStock);
      }
    });

    this.form.get('port').valueChanges.subscribe((port: IPort) => {
      if (this.subscribed) {
        this.stopCommunication().subscribe(() => {
          this.startCommunication(port);
        });
      } else {
        this.startCommunication(port);
      }
    });
  }

  private buildTopic(prefix: string, hash: string) {
    return prefix + '/' + hash;
  }

  private startCommunication(port: IPort) {
    if (!this.subscribed && port) {
      this.subscribed = true;
      const topic = this.buildTopic(environment.websocket.topicPrefix, port.hash);
      this.subscription = this.rxStompService.watch(topic).subscribe((message: Message) => {
        const response = JSON.parse(message.body);
        if (!response.code) {
          this.form.get('quantity').setValue(response.value)
        }

      });
      const configurator = {
        port: this.form.get('port').value,
        topic: topic
      };
      const v = JSON.stringify(configurator);
      this.rxStompService.publish({ destination: environment.websocket.destination, body: v });
    }
  }

  private stopCommunication(): Observable<null> {
    return new Observable((observer) => {
      if (this.subscription) {
        this.subscription.unsubscribe();
        this.subscribed = false;
        observer.next();
      }
    });
  }

  public close() {
    this.stopCommunication();
    this.dialogRef.close();
  }

  public save() {
    const transfer: IStockTransfer = {
      fromProduct: this.currentStock.productId,
      toProduct: (this.form.get('toProduct').value as IProduct).id,
      quantity: this.form.get('quantity').value,
      port: this.form.get('port').value
    }

    this.stockService.transfer(transfer).subscribe((response) => {
      this.snackBar.open(response.message, "Descartar", {
        duration: 5000
      });
    });
    this.close();
  }

  get filteredProducts(): Array<IProduct> {
    if (this.filters.product.value) {
      return this.products.filter(product => {
        return product.largeDescription.toLowerCase().indexOf(this.filters.product.value.toLowerCase()) >= 0;
      });
    } else {
      return this.products;
    }
  }

}
