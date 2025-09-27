import { Injectable } from '@angular/core';
import { IParam, Service } from './service';
import { HttpClient, HttpEvent } from '@angular/common/http';
import { IResponse } from '../interfaces/response';
import { ITicket } from '../interfaces/ticket';
import { Observable } from 'rxjs';
import { SpinnerService } from './spinner.service';
import { SessionStorageService } from 'ngx-webstorage';
import { ITicketFilter } from '../filters/ticket-filter';
import { ITicketMultipleViewFilter } from '../filters/ticket-multiple-view-filter';

@Injectable({
  providedIn: 'root'
})
export class TicketService {



  private static TICKET_LIST = 'api/tickets/';
  private static TICKET_MULTIPLE_LIST = 'api/tickets/multiple';
  private static TICKET = 'api/tickets/ticket';
  private static TICKET_SAVE = 'api/tickets/save';
  private static TICKET_DELETE = 'api/tickets/delete';
  private static TICKET_EXISTS = 'api/tickets/exists';
  private static TICKET_REPRINT = 'api/tickets/reprint';
  private static TICKET_EXPORT = 'api/tickets/export';
  private static TICKET_MULTIPLE_EXPORT = 'api/tickets/multiple/export';
  private static TICKET_IMAGES_FROM_CAMERAS = 'api/tickets/cameras/images';


  constructor(protected http: HttpClient) { }

  public filter(filter: ITicketFilter): Observable<IResponse> {
    return this.http.post<IResponse>(TicketService.TICKET_LIST, filter);
  }

  public export(filter: ITicketFilter): Observable<IResponse> {
    return this.http.post<IResponse>(TicketService.TICKET_EXPORT, filter);
  }

  public getTicket(ticketId: number) {
    const params: Array<IParam> = [
      { name: 'ticketId', value: ticketId }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(TicketService.TICKET, params));
  }

  public reprint(ticketId: number) {
    const params: Array<IParam> = [
      { name: 'ticketId', value: ticketId }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(TicketService.TICKET_REPRINT, params));
  }

  public save(ticket: ITicket): Observable<IResponse> {
    return this.http.post<IResponse>(TicketService.TICKET_SAVE, ticket);
  }

  public delete(ticket: ITicket): Observable<IResponse> {
    return this.http.post<IResponse>(TicketService.TICKET_DELETE, ticket);
  }

  public isNameExists(ticket: string): Observable<IResponse> {
    const params: Array<IParam> = [
      { name: 'ticket', value: ticket }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(TicketService.TICKET_EXISTS, params));
  }

  public filterMultiple(filter: ITicketMultipleViewFilter): Observable<IResponse> {
    return this.http.post<IResponse>(TicketService.TICKET_MULTIPLE_LIST, filter);
  }

  public exportMultiple(filter: ITicketMultipleViewFilter): Observable<IResponse> {
    return this.http.post<IResponse>(TicketService.TICKET_MULTIPLE_EXPORT, filter);
  }

  public imagesFromCameras(portId: number): Observable<IResponse> {
    const params: Array<IParam> = [
      { name: 'portId', value: portId }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(TicketService.TICKET_IMAGES_FROM_CAMERAS, params));
  }

}
