import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { IResponse } from '../interfaces/response';
import { Subject, Observable } from 'rxjs';
import { IUser } from '../interfaces/interfaces';

@Injectable({
  providedIn: 'root'
})
export class SecurityService {

  private static LOGIN = '/security/login';
  private static LOGOUT = 'api/security/logout';

  private accessorEmitter: Subject<IUser> = new Subject<IUser>();

  constructor(protected http: HttpClient) { }

  public login(user: IUser, message: string): Observable<IResponse> {
    return this.http.post<IResponse>(SecurityService.LOGIN, user);
  }

  public setUserData(): Observable<IUser> {
    return this.accessorEmitter.asObservable();
  }

  public updateUserData(user: IUser) {
    this.accessorEmitter.next(user);
  }

  public logout(user: IUser): Observable<IResponse> {
    return this.http.post<IResponse>(SecurityService.LOGOUT, user);
  }


}
