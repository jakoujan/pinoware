import { Injectable } from '@angular/core';
import { IParam, Service } from './service';
import { HttpClient } from '@angular/common/http';
import { IResponse } from '../interfaces/response';
import { Observable } from 'rxjs';
import { IUserFilter } from '../filters/user-filter';
import { IUser } from '../interfaces/interfaces';

@Injectable({
  providedIn: 'root'
})
export class UserService {

  private static USER_LIST = 'api/users/';
  private static USER_SAVE = 'api/users/save';
  private static USER_DELETE = 'api/users/delete';
  private static USER_EXISTS = 'api/users/exists';



  constructor(protected http: HttpClient) { }

  public filter(filter: IUserFilter): Observable<IResponse> {
    return this.http.post<IResponse>(UserService.USER_LIST, filter);
  }

  public save(user: IUser): Observable<IResponse> {
    return this.http.post<IResponse>(UserService.USER_SAVE, user);
  }

  public delete(user: IUser): Observable<IResponse> {
    return this.http.post<IResponse>(UserService.USER_DELETE, user);
  }

  public isNameExists(user: string): Observable<IResponse> {
    const params: Array<IParam> = [
      { name: 'user', value: user }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(UserService.USER_EXISTS, params));
  }
}
