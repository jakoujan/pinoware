import { DataSource } from '@angular/cdk/collections';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { map } from 'rxjs/operators';
import { Observable, of as observableOf, merge } from 'rxjs';
import { IVehicle } from '../../../interfaces/vehicle';
import { ICategory } from '../../../interfaces/category';
import { IVehicleType } from '../../../interfaces/vehicle-type';


/**
 * Data source for the Vehicles view. This class should
 * encapsulate all logic for fetching and manipulating the displayed data
 * (including sorting, pagination, and filtering).
 */
export class VehiclesDataSource extends DataSource<IVehicle> {
  data: Array<IVehicle> = [];
  paginator: MatPaginator;
  sort: MatSort;
  count: number;
  constructor() {
    super();
  }

  /**
   * Connect this data source to the table. The table will only update when
   * the returned stream emits new items.
   * @returns A stream of the items to be rendered.
   */
  connect(): Observable<Array<IVehicle>> {
    // Combine everything that affects the rendered data into one update
    // stream for the data-table to consume.
    const dataMutations = [
      observableOf(this.data),
      this.paginator.page,
      this.sort.sortChange
    ];

    return merge(...dataMutations).pipe(map(() => {
      return this.getPagedData(this.getSortedData([...this.data]));
    }));
  }

  /**
   *  Called when the table is being destroyed. Use this function, to clean up
   * any open connections or free any held resources that were set up during connect.
   */
  disconnect() { }

  /**
   * Paginate the data (client-side). If you're using server-side pagination,
   * this would be replaced by requesting the appropriate data from the server.
   */
  private getPagedData(data: Array<IVehicle>) {
    return data;
  }

  /**
   * Sort the data (client-side). If you're using server-side sorting,
   * this would be replaced by requesting the appropriate data from the server.
   */
  private getSortedData(data: Array<IVehicle>) {
    if (!this.sort.active || this.sort.direction === '') {
      return data;
    }

    return data.sort((a: IVehicle, b: IVehicle) => {
      const isAsc = this.sort.direction === 'asc';
      switch (this.sort.active) {
        case 'description': return compare(a.description, b.description, isAsc);
        case 'driver': return compare(a.driver, b.driver, isAsc);
        case 'plates': return compare(a.plates, b.plates, isAsc);
        case 'weight': return compare(a.weight, b.weight, isAsc);
        case 'vehicleType': return compareType(a.vehicleType, b.vehicleType, isAsc);
        default: return 0;
      }
    });
  }
}

/** Simple sort comparator for example ID/Name columns (for client-side sorting). */
function compare(a: string | number, b: string | number, isAsc: boolean) {
  return (a < b ? -1 : 1) * (isAsc ? 1 : -1);
}

function compareType(typeA: IVehicleType, typeB: IVehicleType, isAsc: boolean) {
  return (typeA.description < typeB.description ? -1 : 1) * (isAsc ? 1 : -1);
}
