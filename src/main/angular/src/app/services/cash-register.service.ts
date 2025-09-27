import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ICashRegister, ICashRegisterDTO } from '../interfaces/interfaces';
import { IResponse } from '../interfaces/response';

@Injectable({
  providedIn: 'root'
})
export class CashRegisterService {

  private static CASH_REGISTER_SAVE = 'api/cash/register/save';
  private static CASH_REGISTER_CLOSING = 'api/cash/register/closing';

  constructor(protected http: HttpClient) { }

  public save(cashRegister: ICashRegister): Observable<IResponse> {
    return this.http.post<IResponse>(CashRegisterService.CASH_REGISTER_SAVE, cashRegister);
  }

  public closing(cashRegisterDTO: ICashRegisterDTO): Observable<IResponse> {
    return this.http.post<IResponse>(CashRegisterService.CASH_REGISTER_CLOSING, cashRegisterDTO);
  }
}
