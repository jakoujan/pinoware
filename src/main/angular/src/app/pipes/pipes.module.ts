import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ParityPipe } from './parity.pipe';
import { StopbitsPipe } from './stopbits.pipe';
import { FolioPipe } from './folio.pipe';
import { StatusPipe } from './status.pipe';
import { AdjustTypePipe } from './adjust-type.pipe';
import { TransactionPipe } from './transaction.pipe';
import { PublicScalePipe } from './public-scale.pipe';
import { MtTypePipe } from './mt-type.pipe';
import { StockMovementTypePipe } from './stock-movement-type.pipe';
import { ScaleTypePipe } from './scale-type.pipe';

@NgModule({
  declarations: [
    ParityPipe,
    StopbitsPipe,
    FolioPipe,
    StatusPipe,
    AdjustTypePipe,
    TransactionPipe,
    PublicScalePipe,
    MtTypePipe,
    StockMovementTypePipe,
    ScaleTypePipe,
  ],
  imports: [
    CommonModule
  ],
  exports: [
    ParityPipe,
    StopbitsPipe,
    FolioPipe,
    StatusPipe,
    AdjustTypePipe,
    TransactionPipe,
    PublicScalePipe,
    MtTypePipe,
    StockMovementTypePipe,
    ScaleTypePipe
  ]
})
export class PipesModule { }
