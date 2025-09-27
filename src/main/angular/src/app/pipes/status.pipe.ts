import { Pipe, PipeTransform } from '@angular/core';
import { Breakpoints } from '@angular/cdk/layout';

@Pipe({
  name: 'status'
})
export class StatusPipe implements PipeTransform {

  transform(value: number): string {
    switch (value) {
      case 1:
        return 'Tara (Vacio)';
      case 2:
        return 'Bruto (Carga)';
      case 3:
        return 'Introducción manual';
    }
  }
}
