import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ICamera, ICashMovementType, IPort, IUser } from '../interfaces/interfaces';
import { IParam, Service } from './service';

@Injectable({
  providedIn: 'root'
})
export class CatalogsService {



  private static COUNTRY_LIST = 'api/catalogs/countries';
  private static STATE_LIST = 'api/catalogs/states';
  private static PRINTER_LIST = 'api/catalogs/printers';
  private static CATEGORY_LIST = 'api/catalogs/categories';
  private static VEHICLE_TYPES_LIST = 'api/catalogs/vehicles/types';
  private static PRINTER_TYPE_LIST = 'api/catalogs/printers/types';
  private static COMPANIES_LIST = 'api/catalogs/companies';
  private static PRODUCTS_LIST = 'api/catalogs/products';
  private static HAULERS_LIST = 'api/catalogs/haulers';
  private static CAMERAS_LIST = 'api/catalogs/cameras';
  private static PORTS_LIST = 'api/catalogs/ports';
  private static WEIGHT_TYPES_LIST = 'api/catalogs/weight/types';
  private static VEHICLE_LIST = 'api/catalogs/vehicles';
  private static PAYMENT_METHODS_LIST = 'api/catalogs/payment/methods';
  private static FORMS_LIST = 'api/catalogs/forms';
  private static USERS_LIST = 'api/catalogs/users';
  private static CASH_MOVEMENT_TYPES_LIST = 'api/catalogs/cash/movement/types';

  constructor(protected http: HttpClient) { }

  public countries(): Observable<any> {
    return this.http.get(CatalogsService.COUNTRY_LIST);
  }

  public states(): Observable<any> {
    return this.http.get(CatalogsService.STATE_LIST);
  }

  public printers(): Observable<any> {
    return this.http.get(CatalogsService.PRINTER_LIST);
  }

  public cameras(): Observable<Array<ICamera>> {
    return this.http.get<Array<ICamera>>(CatalogsService.CAMERAS_LIST);
  }

  public printerTypes(): Observable<any> {
    return this.http.get(CatalogsService.PRINTER_TYPE_LIST);
  }

  public categories(): Observable<any> {
    return this.http.get(CatalogsService.CATEGORY_LIST);
  }

  public vehicleTypes(): Observable<any> {
    return this.http.get(CatalogsService.VEHICLE_TYPES_LIST);
  }

  public companies(): Observable<any> {
    return this.http.get(CatalogsService.COMPANIES_LIST);
  }

  public products(stockable?: boolean): Observable<any> {
    if (stockable) {
      const params: Array<IParam> = [
        { name: 'stockable', value: stockable }
      ];
      return this.http.get(Service.getApiUrl(CatalogsService.PRODUCTS_LIST, params));
    }
    return this.http.get(CatalogsService.PRODUCTS_LIST);
  }

  public haulers(): Observable<any> {
    return this.http.get(CatalogsService.HAULERS_LIST);
  }

  public ports(): Observable<Array<IPort>> {
    return this.http.get<Array<IPort>>(CatalogsService.PORTS_LIST);
  }

  public weightTypes(): Observable<any> {
    return this.http.get(CatalogsService.WEIGHT_TYPES_LIST);
  }

  public vehicles(): Observable<any> {
    return this.http.get(CatalogsService.VEHICLE_LIST);
  }

  public paymentMethods(): Observable<any> {
    return this.http.get(CatalogsService.PAYMENT_METHODS_LIST);
  }

  public forms(): Observable<any> {
    return this.http.get(CatalogsService.FORMS_LIST);
  }

  public users(): Observable<Array<IUser>> {
    return this.http.get<Array<IUser>>(CatalogsService.USERS_LIST);
  }

  public cashMovementTypes(): Observable<Array<ICashMovementType>> {
    return this.http.get<Array<ICashMovementType>>(CatalogsService.CASH_MOVEMENT_TYPES_LIST);
  }
}
