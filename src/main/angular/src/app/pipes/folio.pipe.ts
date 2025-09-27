import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'folio'
})
export class FolioPipe implements PipeTransform {

  transform(value: number): string {
    return value ? this.pad(value, 6) : '';
  }

  private pad(number, size): string {
    var s = number + "";
    while (s.length < size) s = "0" + s;
    return s;
  }

}
