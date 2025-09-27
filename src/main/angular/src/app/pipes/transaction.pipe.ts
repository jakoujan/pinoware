import { Pipe, PipeTransform } from '@angular/core';
import { TRANSACTIONS } from '../catalogs/catalogs';

@Pipe({
  name: 'transaction'
})
export class TransactionPipe implements PipeTransform {



  transform(value: number): string {
    return TRANSACTIONS.find((trx) => {
      if (trx.id === value)
        return trx;
    }).description;

  }

}
