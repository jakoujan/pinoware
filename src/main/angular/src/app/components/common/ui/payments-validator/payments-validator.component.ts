import { Component, forwardRef, OnInit } from '@angular/core';
import { ControlValueAccessor, NG_VALUE_ACCESSOR } from '@angular/forms';
import { ITicketPayment } from 'src/app/interfaces/ticket-payment';

@Component({
  selector: 'payments-validator',
  templateUrl: './payments-validator.component.html',
  styleUrls: ['./payments-validator.component.scss'],
  providers: [
    {
      provide: NG_VALUE_ACCESSOR,
      multi: true,
      useExisting: forwardRef(() => PaymentsValidatorComponent),
    }
  ]
})
export class PaymentsValidatorComponent implements OnInit, ControlValueAccessor {

  payments: Array<ITicketPayment> = [];
  onChage = (payments: Array<ITicketPayment>) => { };
  onTouch = (payments: Array<ITicketPayment>) => { };

  constructor() { }
  
  writeValue(payments: Array<ITicketPayment>): void {
    this.payments = payments;
  }
  registerOnChange(fn: any): void {
    this.onChage = fn;
  }
  registerOnTouched(fn: any): void {
    this.onTouch = fn;
  }

  ngOnInit(): void {
  }

  

}
