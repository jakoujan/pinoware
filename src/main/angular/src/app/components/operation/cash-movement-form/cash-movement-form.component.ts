import { Component, Inject, OnInit } from '@angular/core';
import { UntypedFormBuilder, UntypedFormGroup, Validators } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { onlyNumber } from 'src/app/helpers/validation-helpers';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { ICashMovement, ICashMovementType, IPaymentMethod } from 'src/app/interfaces/interfaces';
import { CatalogsService } from 'src/app/services/catalogs.service';

@Component({
  selector: 'app-cash-movement-form',
  templateUrl: './cash-movement-form.component.html',
  styleUrls: ['./cash-movement-form.component.scss']
})
export class CashMovementFormComponent implements OnInit {

  form: UntypedFormGroup;
  movement: ICashMovement;
  types: Array<ICashMovementType> = [];
  methods: Array<IPaymentMethod> = [];

  constructor(private formBuilder: UntypedFormBuilder, private catalogService: CatalogsService, public dialogRef: MatDialogRef<CashMovementFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData) { }

  ngOnInit(): void {
    this.movement = this.data.entity;
    this.catalogService.paymentMethods().subscribe(methods => this.methods = methods);
    this.catalogService.cashMovementTypes().subscribe(types => this.types = types);
    this.form = this.formBuilder.group({
      movementType: [this.movement.movementType, Validators.required],
      amount: [this.movement.amount, Validators.compose([Validators.required, onlyNumber, Validators.min(0.01)])],
      paymentMethod: [this.movement.paymentMethod, Validators.required],
      concept: [this.movement.concept, Validators.required]
    });
  }

  public close() {
    this.dialogRef.close();
  }

  public save() {
    this.movement.movementType = this.form.get('movementType').value;
    this.movement.amount = this.form.get('amount').value;
    this.movement.paymentMethod = this.form.get('paymentMethod').value;
    this.movement.concept = this.form.get('concept').value;
    this.dialogRef.close(this.movement);
  }



  compare(val1, val2) {
    return val1.id === val2.id;
  }

}
