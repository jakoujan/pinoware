import { Component, forwardRef, Input, OnInit } from '@angular/core';
import { ControlValueAccessor, NG_VALUE_ACCESSOR } from '@angular/forms';
import { ITicket } from 'src/app/interfaces/ticket';

@Component({
  selector: 'product-count',
  templateUrl: './product-count.component.html',
  styleUrls: ['./product-count.component.scss'],
  providers: [{
    provide: NG_VALUE_ACCESSOR,
    useExisting: forwardRef(() => ProductCountComponent),
    multi: true
  }]
})
export class ProductCountComponent implements OnInit, ControlValueAccessor {

  @Input('ticket')
  ticket: ITicket;
  disabled: boolean = true;

  constructor() { }

  ngOnInit(): void {
  }

  value: number = 0;

  onChange: (_: any) => void = (_: any) => { };
  onTouched: () => void = () => { };
  updateChanges() {
    this.onChange(this.value);
  }

  /**
   * Writes a new item to the element.
   * @param value the value
   */
  writeValue(value: number): void {
    this.value = value;
    this.updateChanges();
  }

  /**
   * Registers a callback function that should be called when the control's value changes in the UI.
   * @param fn
   */
  registerOnChange(fn: any): void {
    this.onChange = fn;
  }

  /**
   * Registers a callback function that should be called when the control receives a blur event.
   * @param fn
   */
  registerOnTouched(fn: any): void {
    this.onTouched = fn;
  }

  setDisabledState(isDisabled: boolean): void {
    this.disabled = isDisabled;
  }

}
