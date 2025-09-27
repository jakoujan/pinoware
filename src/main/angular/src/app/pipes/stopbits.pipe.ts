import { Pipe, PipeTransform } from '@angular/core';
import { ISerialPortItem } from '../components/serial/serial-port-item';
import { SerialPortData } from '../components/serial/serial-port-data';
import { IPort } from '../interfaces/interfaces';

@Pipe({
  name: 'stopbits'
})
export class StopbitsPipe implements PipeTransform {

  transform(value: IPort): string {
    if (value.type === 1) {
      let stopbit: ISerialPortItem = SerialPortData.findStopbit(value.stopbits);
      return stopbit ? stopbit.description : '';
    } else {
      return '';
    }
  }

}
