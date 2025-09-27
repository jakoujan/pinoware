import { Injectable } from '@angular/core';
import { IParam, Service } from './service';
import { HttpClient, HttpEvent } from '@angular/common/http';
import { IResponse } from '../interfaces/response';
import { IHauler } from '../interfaces/hauler';
import { Observable } from 'rxjs';
import { SpinnerService } from './spinner.service';
import { SessionStorageService } from 'ngx-webstorage';
import { IHaulerFilter } from '../filters/hauler-filter';

@Injectable({
  providedIn: 'root'
})
export class HaulerService {

  private static HAULER_LIST = 'api/haulers/';
  private static HAULER_SAVE = 'api/haulers/save';
  private static HAULER_DELETE = 'api/haulers/delete';
  private static HAULER_EXISTS = 'api/haulers/exists';



  constructor(protected http: HttpClient) { }

  public filter(filter: IHaulerFilter): Observable<IResponse> {
    return this.http.post<IResponse>(HaulerService.HAULER_LIST, filter);
  }

  public save(hauler: IHauler): Observable<IResponse> {
    return this.http.post<IResponse>(HaulerService.HAULER_SAVE, hauler);
  }

  public delete(hauler: IHauler): Observable<IResponse> {
    return this.http.post<IResponse>(HaulerService.HAULER_DELETE, hauler);
  }

  public isNameExists(hauler: string): Observable<IResponse> {
    const params: Array<IParam> = [
      { name: 'hauler', value: hauler }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(HaulerService.HAULER_EXISTS, params));
  }
}
