import { Injectable } from '@angular/core';
import { IParam, Service } from './service';
import { HttpClient } from '@angular/common/http';
import { IResponse } from '../interfaces/response';
import { Observable } from 'rxjs';
import { ICamera } from '../interfaces/interfaces';
import { ICameraFilter } from '../filters/filter';

@Injectable({
  providedIn: 'root'
})
export class CameraService {

  private static CAMERA_LIST = 'api/cameras/';
  private static CAMERA_SAVE = 'api/cameras/save';
  private static CAMERA_DELETE = 'api/cameras/delete';
  private static CAMERA_EXISTS = 'api/cameras/exists';

  constructor(protected http: HttpClient) { }

  public filter(filter: ICameraFilter): Observable<IResponse> {
    return this.http.post<IResponse>(CameraService.CAMERA_LIST, filter);
  }

  public save(camera: ICamera): Observable<IResponse> {
    return this.http.post<IResponse>(CameraService.CAMERA_SAVE, camera);
  }

  public delete(camera: ICamera): Observable<IResponse> {
    return this.http.post<IResponse>(CameraService.CAMERA_DELETE, camera);
  }

  public isNameExists(camera: string): Observable<IResponse> {
    const params: Array<IParam> = [
      { name: 'camera', value: camera }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(CameraService.CAMERA_EXISTS, params));
  }
}
