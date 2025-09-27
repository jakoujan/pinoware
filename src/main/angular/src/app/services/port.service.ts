import { Injectable } from '@angular/core';
import { IParam, Service } from './service';
import { HttpClient } from '@angular/common/http';
import { IResponse } from '../interfaces/response';
import { Observable } from 'rxjs';
import { IPort } from '../interfaces/interfaces';
import { IPortFilter } from '../filters/filter';

@Injectable({
  providedIn: 'root'
})
export class PortService {

  private static PORT_LIST = 'api/ports/';
  private static PORT_SAVE = 'api/ports/save';
  private static PORT_DELETE = 'api/ports/delete';
  private static PORT_EXISTS = 'api/ports/exists';



  constructor(protected http: HttpClient) { }

  public filter(filter: IPortFilter): Observable<IResponse> {
    return this.http.post<IResponse>(PortService.PORT_LIST, filter);
  }

  public save(port: IPort): Observable<IResponse> {
    return this.http.post<IResponse>(PortService.PORT_SAVE, port);
  }

  public delete(port: IPort): Observable<IResponse> {
    return this.http.post<IResponse>(PortService.PORT_DELETE, port);
  }

  public isNameExists(port: string): Observable<IResponse> {
    const params: Array<IParam> = [
      { name: 'port', value: port }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(PortService.PORT_EXISTS, params));
  }
}
