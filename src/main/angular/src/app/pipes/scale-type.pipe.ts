import { Pipe, PipeTransform } from '@angular/core';
import { SCALE_TYPE } from '../catalogs/catalogs';

@Pipe({
  name: 'scaleType'
})
export class ScaleTypePipe implements PipeTransform {

  transform(value: number): string {
    return SCALE_TYPE.find(type => {
      if (type.id === value)
        return type;
    }).description;
  }

}
