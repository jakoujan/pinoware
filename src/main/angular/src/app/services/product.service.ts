import { Injectable } from '@angular/core';
import { HttpClient, HttpEvent } from '@angular/common/http';
import { Service } from './service';
import { IProductFilter } from '../filters/product-filter';
import { IResponse } from '../interfaces/response';
import { Observable } from 'rxjs';
import { IProduct } from '../interfaces/interfaces';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  private static PRODUCT_LIST = 'api/products';
  private static PRODUCT = 'api/products/product';
  private static PRODUCT_SAVE = 'api/products/save';
  private static PRODUCT_DELETE = 'api/products/delete';



  constructor(protected http: HttpClient) { }

  public filter(filter: IProductFilter): Observable<IResponse> {
    return this.http.post<IResponse>(ProductService.PRODUCT_LIST, filter);
  }

  public save(product: IProduct): Observable<IResponse> {
    return this.http.post<IResponse>(ProductService.PRODUCT_SAVE, product);
  }

  public delete(product: IProduct): Observable<IResponse> {
    return this.http.post<IResponse>(ProductService.PRODUCT_DELETE, product);
  }

  public getProduct(id: number): Observable<IResponse> {
    const params = [
      {
        name: 'id',
        value: id
      }
    ];
    return this.http.get<IResponse>(Service.getApiUrl(ProductService.PRODUCT, params));
  }

}