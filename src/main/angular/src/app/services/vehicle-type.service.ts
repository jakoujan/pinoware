import { Injectable } from '@angular/core';
import { IParam, Service } from './service';
import { HttpClient, HttpEvent } from '@angular/common/http';
import { IResponse } from '../interfaces/response';
import { IVehicleType } from '../interfaces/vehicle-type';
import { Observable } from 'rxjs';
import { SpinnerService } from './spinner.service';
import { SessionStorageService } from 'ngx-webstorage';
import { IVehicleTypeFilter } from '../filters/vehicle-type-filter';

@Injectable({
  providedIn: 'root'
})
export class VehicleTypeService {

  private static VEHICLE_TYPE_LIST = 'api/vehicles/types/';
  private static VEHICLE_TYPE_SAVE = 'api/vehicles/types/save';
  private static VEHICLE_TYPE_DELETE = 'api/vehicles/types/delete';
  private static VEHICLE_TYPE_EXISTS = 'api/vehicles/types/exists';



  constructor(protected http: HttpClient) { }

  public filter(filter: IVehicleTypeFilter): Observable<IResponse> {
    return this.http.post<IResponse>(VehicleTypeService.VEHICLE_TYPE_LIST, filter);
  }

  public save(vehicleType: IVehicleType): Observable<IResponse> {
    return this.http.post<IResponse>(VehicleTypeService.VEHICLE_TYPE_SAVE, vehicleType);
  }

  public delete(vehicleType: IVehicleType): Observable<IResponse> {
    return this.http.post<IResponse>(VehicleTypeService.VEHICLE_TYPE_DELETE, vehicleType);
  }

  public isNameExists(vehicleType: string): Observable<IResponse> {
    const params: Array<IParam> = [
      { name: 'vehicleType', value: vehicleType }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(VehicleTypeService.VEHICLE_TYPE_EXISTS, params));
  }
}
