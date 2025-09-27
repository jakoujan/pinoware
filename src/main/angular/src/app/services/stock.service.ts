import { Injectable } from '@angular/core';
import { IParam, Service } from './service';
import { HttpClient } from '@angular/common/http';
import { SpinnerService } from './spinner.service';
import { SessionStorageService } from 'ngx-webstorage';
import { IResponse } from '../interfaces/response';
import { ICurrentStockFilter, IStockMovementDetailFilter } from '../filters/filter';
import { ICurrentStock, IStock, IStockTransfer } from '../interfaces/interfaces';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class StockService {

  private static STOCK_LIST = '/api/stocks';
  private static GET_STOCK = '/api/stocks/get';
  private static STOCK_EXPORT = '/api/stocks/export';
  private static STOCK_INITIALIZE = '/api/stocks/initialize';
  private static STOCK = '/api/stocks/initialize/stock';
  private static STOCK_SAVE = '/api/stocks/save';
  private static STOCK_MOVEMENTS = '/api/stocks/record/movements';
  private static STOCK_MOVEMENTS_EXPORT = '/api/stocks/record/movements/export';
  private static STOCK_TRANSFER = '/api/stocks/transfer';
  private static STOCK_EVIDENCE_MOVEMENTS = '/api/stocks/record/movement/evidence';

  constructor(protected http: HttpClient) { }

  public filter(filter: ICurrentStockFilter): Observable<IResponse> {
    return this.http.post<IResponse>(StockService.STOCK_LIST, filter);
  }

  public get(productId: number): Observable<IStock> {
    const params: Array<IParam> = [
      { name: 'productId', value: productId }
    ];
    return this.http.get<IStock>(Service.getApiUrl(StockService.GET_STOCK, params));
  }

  public initialize(filter: ICurrentStockFilter): Observable<IResponse> {
    return this.http.post<IResponse>(StockService.STOCK_INITIALIZE, filter);
  }

  public initializeStock(stocks: Array<ICurrentStock>): Observable<IResponse> {
    return this.http.post<IResponse>(StockService.STOCK, stocks);
  }

  public save(stock: ICurrentStock): Observable<IResponse> {
    return this.http.post<IResponse>(StockService.STOCK_SAVE, stock);
  }

  public movements(filter: IStockMovementDetailFilter): Observable<IResponse> {
    return this.http.post<IResponse>(StockService.STOCK_MOVEMENTS, filter);
  }

  public export(filter: ICurrentStockFilter): Observable<IResponse> {
    return this.http.post<IResponse>(StockService.STOCK_EXPORT, filter);
  }

  public exportDetail(filter: IStockMovementDetailFilter): Observable<IResponse> {
    return this.http.post<IResponse>(StockService.STOCK_MOVEMENTS_EXPORT, filter);
  }

  public transfer(transfer: IStockTransfer): Observable<IResponse> {
    return this.http.post<IResponse>(StockService.STOCK_TRANSFER, transfer);
  }

  public evidence(id: number): Observable<IResponse> {
    const params: Array<IParam> = [
      { name: 'movementId', value: id }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(StockService.STOCK_EVIDENCE_MOVEMENTS, params));
  }
}