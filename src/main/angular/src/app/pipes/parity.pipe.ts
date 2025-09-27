import { Pipe, PipeTransform } from '@angular/core';
import { ISerialPortItem } from '../components/serial/serial-port-item';
import { SerialPortData } from '../components/serial/serial-port-data';
import { IPort } from '../interfaces/interfaces';

@Pipe({
  name: 'parity'
})
export class ParityPipe implements PipeTransform {

  transform(value: IPort, args?: any): string {
    if (value.type === 1) {
      const parity: ISerialPortItem = SerialPortData.findParity(value.parity);
      return parity ? parity.description : '';
    } else {
      return '';
    }
  }

}
