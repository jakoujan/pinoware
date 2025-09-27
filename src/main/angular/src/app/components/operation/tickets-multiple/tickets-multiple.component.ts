import { Component, OnInit, ViewChild, ChangeDetectorRef } from "@angular/core";
import { MatPaginator, PageEvent } from "@angular/material/paginator";
import { MatSort } from "@angular/material/sort";
import { MatTable } from "@angular/material/table";
import { TicketsDataSource } from "./tickets-datasource";
import { ITicket } from "src/app/interfaces/ticket";
import { MatDialog } from "@angular/material/dialog";
import { MatSnackBar } from "@angular/material/snack-bar";
import { ConfirmationDialogService } from "../../common/ui/confirmation-dialog/confirmation-dialog.service";
import { NavigationService } from "src/app/services/navigation.service";
import { BaseComponent } from "../../modules/base-component/base-component.component";
import { ITicketMultipleViewFilter } from "src/app/filters/ticket-multiple-view-filter";
import { TicketService } from "src/app/services/ticket.service";
import { ITicketView } from "src/app/interfaces/view/ticket-view";
import { Router } from "@angular/router";
import { SessionStorageService } from "ngx-webstorage";
import { constants } from "src/environments/environment";
import { ICompany } from "src/app/interfaces/company";
import { CatalogsService } from "src/app/services/catalogs.service";
import * as moment from "moment";
import { ITicketMultipleView } from 'src/app/interfaces/view/ticket-multiple-view';
import { TicketViewerComponent } from '../ticket-viewer/ticket-viewer.component';

@Component({
  selector: 'app-tickets-multiple',
  templateUrl: './tickets-multiple.component.html',
  styleUrls: ['./tickets-multiple.component.scss']
})
export class TicketsMultipleComponent extends BaseComponent implements OnInit {

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @ViewChild(MatTable) table: MatTable<ITicketMultipleView>;
  dataSource: TicketsDataSource;
  /** Columns displayed in the table. Columns IDs can be added, removed, or reordered. */
  displayedColumns = [
    "ticketId",
    "actions",
    "ticketDate",
    "company",
    "truckId",
    "weightsCount",
  ];
  companies: Array<ICompany> = [];
  filters = {
    company: undefined,
  };
  filter: ITicketMultipleViewFilter = {
    entity: {
      ticketId: undefined,
      type: 2,
      status: undefined,
      companyId: undefined,
      company: undefined,
      truckId: undefined,
      ticketDate: undefined,
      weightsCount: undefined,
      transaction: undefined
    },
    pageable: true,
    open: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20,
  };
  constructor(
    private ticketService: TicketService,
    private changeDetectorRefs: ChangeDetectorRef,
    private dialog: MatDialog,
    private snackBar: MatSnackBar,
    private router: Router,
    protected navigationService: NavigationService,
    private sessionStorage: SessionStorageService,
    private catalogService: CatalogsService,
    private confirmationDialog: ConfirmationDialogService
  ) {
    super(navigationService);
  }
  ngOnDestroy(): void {
    super.destroy();
  }

  ngOnInit() {
    this.filter.startDate = moment().startOf("week").toDate();
    this.filter.endDate = moment().endOf("week").toDate();
    this.catalogService
      .companies()
      .subscribe((companies) => (this.companies = companies));

    this.setFilter();
  }

  ngAfterViewInit() { }

  public setFilter() {
    this.ticketService.filterMultiple(this.filter).subscribe((response) => {
      this.dataSource = new TicketsDataSource();
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;
      this.dataSource.data = response.fields.data;
      this.dataSource.count = response.fields.count;
      this.table.dataSource = this.dataSource;
      this.changeDetectorRefs.detectChanges();
    });
  }

  public cleanFilter() {
    this.filter = {
      entity: {
        ticketId: undefined,
        type: 2,
        status: undefined,
        companyId: undefined,
        company: undefined,
        truckId: undefined,
        ticketDate: undefined,
        weightsCount: undefined,
        transaction: undefined
      },
      pageable: true,
      open: true,
      startDate: undefined,
      endDate: undefined,
      hidden: false,
      page: 0,
      rows: 20,
    };
    this.setFilter();
  }

  public pageChangeEvent(event: PageEvent) {
    this.filter.rows = event.pageSize;
    this.filter.page = event.pageIndex;
    this.setFilter();
  }

  toggleSearchBar() {
    this.filter.hidden = !this.filter.hidden;
  }

  public addRow() {
    const entity: ITicket = {
      id: undefined,
      type: undefined,
      transaction: undefined,
      company: undefined,
      product: undefined,
      port: undefined,
      user: undefined,
      status: undefined,
      date: new Date(),
      purchaseOrder: undefined,
      inputDate: new Date(),
      tareWeight: undefined,
      outputDate: undefined,
      grossWeight: undefined,
      truckId: undefined,
      operator: undefined,
      driverLicenseCode: undefined,
      source: undefined,
      destination: undefined,
      trailerCode: undefined,
      netWeight: undefined,
      observation: undefined,
      vehicle: undefined,
      price: undefined,
      charged: undefined,
      vehicleType: undefined,
      hauler: undefined,
      applyAdjust: undefined,
      adjust: undefined,
      adjustType: undefined,
      weights: [],
      images: [],
      form: undefined,
      products: []
    };
    this.showForm(entity);
  }

  public findTicket(tv: ITicketView) {
    this.ticketService.getTicket(tv.ticketId).subscribe((response) => {
      if (response.code === 0) {
        this.showForm(response.fields.ticket);
      } else {
        this.snackBar.open(response.message, "Descartar");
      }
    });
  }

  public viewTicket(ticket: ITicketView) {
    this.ticketService.getTicket(ticket.ticketId).subscribe(response => {
      this.dialog.open(TicketViewerComponent, {
        width: '1200px',
        disableClose: true,
        data: { entity: response.fields.ticket }
      });
    });
  }

  public showForm(entity: ITicket) {
    this.sessionStorage.store(constants.TICKET, entity);
    this.router.navigate(["/modules/ticket/multiple"]);
  }

  public reprint(tv: ITicketView) {
    this.ticketService.reprint(tv.ticketId).subscribe((response) => {
      if (response.code === 0) {
        this.confirmationDialog.showConfirmationDialog(response.message);
      } else {
        this.snackBar.open(response.message, "Descartar");
      }
    });
  }

  filterCompanies($event) {
    this.filters.company = $event;
  }

  get filteredCompanies(): Array<ICompany> {
    if (this.filters.company) {
      return this.companies.filter((company) => {
        return (
          company.name
            .toLowerCase()
            .indexOf(this.filters.company.toLowerCase()) >= 0
        );
      });
    } else {
      return this.companies;
    }
  }

  public checkTicketStatus(ticket: ITicketView, status: Array<number>): boolean {
    return status.some((st) => {
      if (st === ticket.status) {
        return true;
      }
    });
  }





  public exportData() {
    this.ticketService.exportMultiple(this.filter).subscribe((response) => {
      const file = response.fields.file;
      this.save(
        "golitah-reporte-tickets.xlsx",
        file,
        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
      );
    });
  }

  private save(name, data, type) {
    let anchor = document.createElement("a");
    anchor.href = "data:" + type + ";base64," + data;
    anchor.download = name;
    anchor.title = name;
    anchor.click();
  }

}
