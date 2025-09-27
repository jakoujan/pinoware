import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { IPaymentMethodFilter } from '../filters/payment-method-filter';
import { IPaymentMethod } from '../interfaces/interfaces';
import { IResponse } from '../interfaces/response';

@Injectable({
  providedIn: 'root'
})
export class PaymentMethodService {

  private static PAYMENT_METHOD_LIST = 'api/payment/methods/';
  private static PAYMENT_METHOD_SAVE = 'api/payment/methods/save';
  private static PAYMENT_METHOD_DELETE = 'api/payment/methods/delete';



  constructor(protected http: HttpClient) { }

  public filter(filter: IPaymentMethodFilter): Observable<IResponse> {
    return this.http.post<IResponse>(PaymentMethodService.PAYMENT_METHOD_LIST, filter);
  }

  public save(paymentMethod: IPaymentMethod): Observable<IResponse> {
    return this.http.post<IResponse>(PaymentMethodService.PAYMENT_METHOD_SAVE, paymentMethod);
  }

  public delete(paymentMethod: IPaymentMethod): Observable<IResponse> {
    return this.http.post<IResponse>(PaymentMethodService.PAYMENT_METHOD_DELETE, paymentMethod);
  }
}
