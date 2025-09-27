import { Component, OnInit } from '@angular/core';
import { ICashMovementView, ICashRegister, ICashRegisterDTO, IUser } from 'src/app/interfaces/interfaces';
import * as moment from 'moment';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { CashRegisterService } from 'src/app/services/cash-register.service';
import { MatDialog, MatDialogRef } from '@angular/material/dialog';

@Component({
  selector: 'app-cash-register-closing',
  templateUrl: './cash-register-closing.component.html',
  styleUrls: ['./cash-register-closing.component.scss']
})
export class CashRegisterClosingComponent implements OnInit {

  dto: ICashRegisterDTO = {
    date: moment().toDate(),
    user: undefined
  }
  users: Array<IUser> = [];
  displayedColumns = [
    "id",
    "movementDate",
    "concept",
    "amount"
  ];
  outCashRecords: Array<ICashMovementView> = [];
  inCashRecords: Array<ICashMovementView> = [];
  outCashAmount: number = 0;
  inCashAmount: number = 0;
  cashRegister: ICashRegister = {
    id: undefined,
    movementType: undefined,
    movementDate: undefined,
    amount: undefined,
    observations: undefined,
    user: undefined,
  };
  constructor(private catalogService: CatalogsService, private cashRegisterService: CashRegisterService, public dialogRef: MatDialogRef<CashRegisterClosingComponent>) { }

  ngOnInit(): void {
    this.catalogService.users().subscribe((users) => (this.users = users));
  }

  public setFilter() {
    this.cashRegisterService.closing(this.dto).subscribe((response) => {
      console.log(response);
      this.inCashRecords = response.fields.inCashRecords;
      this.outCashRecords = response.fields.outCashRecords;
      this.inCashAmount = response.fields.inCashAmount;
      this.outCashAmount = response.fields.outCashAmount;
      this.cashRegister = response.fields.cashRegister;
    });
  }

  clean() {
    this.dto = {
      date: moment().toDate(),
      user: undefined
    }
    this.setFilter();
  }

  public close() {
    this.dialogRef.close();
  }

}
