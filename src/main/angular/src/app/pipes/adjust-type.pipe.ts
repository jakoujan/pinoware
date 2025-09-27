import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'adjustType'
})
export class AdjustTypePipe implements PipeTransform {

  transform(value: number): string {
    return value === 1 ? " %" : ' Kg' ;
  }

}
