import { Injectable } from '@angular/core';
import { IParam, Service } from './service';
import { HttpClient, HttpEvent } from '@angular/common/http';
import { IResponse } from '../interfaces/response';
import { ICompany } from '../interfaces/company';
import { Observable } from 'rxjs';
import { SpinnerService } from './spinner.service';
import { SessionStorageService } from 'ngx-webstorage';
import { ICompanyFilter } from '../filters/company-filter';

@Injectable({
  providedIn: 'root'
})
export class CompanyService {

  private static COMPANY_LIST = 'api/companies/';
  private static COMPANY_SAVE = 'api/companies/save';
  private static COMPANY_DELETE = 'api/companies/delete';
  private static COMPANY_EXISTS = 'api/companies/exists';



  constructor(protected http: HttpClient) { }

  public filter(filter: ICompanyFilter): Observable<IResponse> {
    return this.http.post<IResponse>(CompanyService.COMPANY_LIST, filter);
  }

  public save(company: ICompany): Observable<IResponse> {
    return this.http.post<IResponse>(CompanyService.COMPANY_SAVE, company);
  }

  public delete(company: ICompany): Observable<IResponse> {
    return this.http.post<IResponse>(CompanyService.COMPANY_DELETE, company);
  }

  public isNameExists(company: string): Observable<IResponse> {
    const params: Array<IParam> = [
      { name: 'company', value: company }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(CompanyService.COMPANY_EXISTS, params));
  }
}
