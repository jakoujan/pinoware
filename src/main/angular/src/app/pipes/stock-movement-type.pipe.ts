import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'stockMovementType'
})
export class StockMovementTypePipe implements PipeTransform {

  transform(value: number): string {
    return value === 1 ? 'Venta' : 'Compra';
  }

}
