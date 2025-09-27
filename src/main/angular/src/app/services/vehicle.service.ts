import { Injectable } from '@angular/core';
import { Service } from './service';
import { HttpClient, HttpEvent } from '@angular/common/http';
import { IResponse } from '../interfaces/response';
import { IVehicle } from '../interfaces/vehicle';
import { Observable } from 'rxjs';
import { SpinnerService } from './spinner.service';
import { SessionStorageService } from 'ngx-webstorage';
import { IVehicleFilter } from '../filters/vehicle-filter';

@Injectable({
  providedIn: 'root'
})
export class VehicleService {

  private static VEHICLE_LIST = 'api/vehicles/';
  private static VEHICLE_SAVE = 'api/vehicles/save';
  private static VEHICLE_DELETE = 'api/vehicles/delete';
  private static VEHICLE_EXISTS = 'api/vehicles/exists';



  constructor(protected http: HttpClient) { }

  public filter(filter: IVehicleFilter): Observable<IResponse> {
    return this.http.post<IResponse>(VehicleService.VEHICLE_LIST, filter);
  }

  public save(vehicle: IVehicle): Observable<IResponse> {
    return this.http.post<IResponse>(VehicleService.VEHICLE_SAVE, vehicle);
  }

  public delete(vehicle: IVehicle): Observable<IResponse> {
    return this.http.post<IResponse>(VehicleService.VEHICLE_DELETE, vehicle);
  }
}
