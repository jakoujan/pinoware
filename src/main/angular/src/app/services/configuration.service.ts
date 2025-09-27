import { Injectable } from "@angular/core";
import { Service } from "./service";
import { HttpClient } from "@angular/common/http";
import { SpinnerService } from "./spinner.service";
import { SessionStorageService } from "ngx-webstorage";
import { IResponse } from "../interfaces/response";
import { IConfiguration } from "../interfaces/configuration";
import { IData } from "../interfaces/data";
import { Observable } from "rxjs";

@Injectable({
  providedIn: "root",
})
export class ConfigurationService {
  private static CONFIGURATION = "/api/configuration/";
  private static CONFIGURATION_SAVE = "/api/configuration/save";
  private static ACTIVATION = "/api/configuration/activation";

  constructor(
    protected http: HttpClient) { }

  public load(): Observable<IResponse> {
    return this.http.get<IResponse>(ConfigurationService.CONFIGURATION);
  }

  public save(configuration: IConfiguration): Observable<IResponse> {
    return this.http.post<IResponse>(
      ConfigurationService.CONFIGURATION_SAVE,
      configuration
    );
  }

  activate(data: IData) {
    return this.http.post(ConfigurationService.ACTIVATION, data);
  }
}
