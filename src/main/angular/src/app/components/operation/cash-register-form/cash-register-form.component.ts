import { Component, Inject, OnInit } from '@angular/core';
import { UntypedFormBuilder, UntypedFormGroup, Validators } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { onlyNumber } from 'src/app/helpers/validation-helpers';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { ICashRegister, Item } from 'src/app/interfaces/interfaces';
import { CashRegisterService } from 'src/app/services/cash-register.service';

@Component({
  selector: 'app-cash-register-form',
  templateUrl: './cash-register-form.component.html',
  styleUrls: ['./cash-register-form.component.scss']
})
export class CashRegisterFormComponent implements OnInit {

  form: UntypedFormGroup;

  constructor(private formBuilder: UntypedFormBuilder, public dialogRef: MatDialogRef<CashRegisterFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private cashRegisterService: CashRegisterService) { }

  ngOnInit(): void {
    this.form = this.formBuilder.group({
      amount: [undefined, Validators.compose([Validators.required, onlyNumber, Validators.min(0)])],
      observations: [undefined]
    });
  }

  save() {
    const cashRegister: ICashRegister = {
      amount: this.form.get('amount').value,
      id: undefined,
      movementDate: undefined,
      movementType: undefined,
      observations: this.form.get('observations').value,
      user: undefined
    }
    this.cashRegisterService.save(cashRegister).subscribe(response => {
      this.dialogRef.close();
    });
  }

}
