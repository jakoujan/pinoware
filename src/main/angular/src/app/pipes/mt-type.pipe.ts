import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'mtType'
})
export class MtTypePipe implements PipeTransform {

  transform(value: boolean): string {
    console.log(value);
    return value ? 'si' : 'no';
  }

}
