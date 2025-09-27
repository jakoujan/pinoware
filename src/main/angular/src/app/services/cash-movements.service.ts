import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ICashMovementFilter } from '../filters/filter';
import { ICashMovement } from '../interfaces/interfaces';
import { IResponse } from '../interfaces/response';
import { Service } from './service';

@Injectable({
  providedIn: 'root'
})
export class CashMovementsService {

  private static CASH_MOVEMENT_LIST = 'api/cash/movement';
  private static CASH_MOVEMENT = 'api/cash/movement/get';
  private static CASH_MOVEMENT_SAVE = 'api/cash/movement/save';
  private static CASH_MOVEMENT_DELETE = 'api/cash/movement/delete';
  private static CASH_MOVEMENT_EXPORT = 'api/cash/movement/export';



  constructor(protected http: HttpClient) { }

  public filter(filter: ICashMovementFilter): Observable<IResponse> {
    return this.http.post<IResponse>(CashMovementsService.CASH_MOVEMENT_LIST, filter);
  }

  public save(cashMovement: ICashMovement): Observable<IResponse> {
    return this.http.post<IResponse>(CashMovementsService.CASH_MOVEMENT_SAVE, cashMovement);
  }

  public delete(cashMovement: ICashMovement): Observable<IResponse> {
    return this.http.post<IResponse>(CashMovementsService.CASH_MOVEMENT_DELETE, cashMovement);
  }

  public getCashMovement(id: number): Observable<IResponse> {
    const params = [
      {
        name: 'id',
        value: id
      }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(CashMovementsService.CASH_MOVEMENT, params));
  }

  public export(filter: ICashMovementFilter): Observable<IResponse> {
    return this.http.post<IResponse>(CashMovementsService.CASH_MOVEMENT_EXPORT, filter);
  }
}
