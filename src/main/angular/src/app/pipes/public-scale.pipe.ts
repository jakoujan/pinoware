import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'publicScale'
})
export class PublicScalePipe implements PipeTransform {

  transform(value: boolean): string {
    return value ? 'done' : '';
  }

}
