import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { KeyboardDirective } from './keyboard.directive';
import { DisableControlDirective } from './disable-control.directive';



@NgModule({
  declarations: [
    KeyboardDirective,
    DisableControlDirective
  ],
  imports: [
    CommonModule
  ],
  exports: [
    KeyboardDirective,
    DisableControlDirective
  ]
})
export class DirectivesModule { }
