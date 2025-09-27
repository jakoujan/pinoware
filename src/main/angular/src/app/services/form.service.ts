import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { SessionStorageService } from 'ngx-webstorage';
import { Observable } from 'rxjs';
import { IFormFilter } from '../filters/form-filter';
import { IForm } from '../interfaces/form';
import { IResponse } from '../interfaces/response';
import { Service } from './service';
import { SpinnerService } from './spinner.service';

@Injectable({
  providedIn: 'root'
})
export class FormService {

  private static FORM_LIST = 'api/forms/';
  private static FORM_SAVE = 'api/forms/save';
  private static FORM_DELETE = 'api/forms/delete';



  constructor(protected http: HttpClient) {}

  public filter(filter: IFormFilter): Observable<IResponse> {
    return this.http.post<IResponse>(FormService.FORM_LIST, filter);
  }

  public save(form: IForm): Observable<IResponse> {
    return this.http.post<IResponse>(FormService.FORM_SAVE, form);
  }

  public delete(form: IForm): Observable<IResponse> {
    return this.http.post<IResponse>(FormService.FORM_DELETE, form);
  }
}
