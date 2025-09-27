import { Component, Inject, OnInit } from '@angular/core';
import { UntypedFormBuilder, UntypedFormGroup, Validators } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';

@Component({
  selector: 'app-payment-method-form',
  templateUrl: './payment-method-form.component.html',
  styleUrls: ['./payment-method-form.component.scss']
})
export class PaymentMethodFormComponent implements OnInit {
  form: UntypedFormGroup;
  constructor(private fb: UntypedFormBuilder, public dialogRef: MatDialogRef<PaymentMethodFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData) { }

  ngOnInit(): void {
    this.form = this.fb.group({
      paymentMethod: [this.data.entity.paymentMethod, Validators.required],
    });
  }

  save() {
    this.data.entity.paymentMethod = this.form.controls.paymentMethod.value;
    this.dialogRef.close(this.data);
  }

  close() {
    this.dialogRef.close();
  }

}
