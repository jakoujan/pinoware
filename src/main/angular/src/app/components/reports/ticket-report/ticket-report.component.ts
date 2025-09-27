import { AfterViewInit, ChangeDetectorRef, Component, OnDestroy, OnInit, ViewChild } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { MatPaginator, PageEvent } from '@angular/material/paginator';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatSort } from '@angular/material/sort';
import { MatTable } from '@angular/material/table';
import { Router } from '@angular/router';
import { SessionStorageService } from 'ngx-webstorage';
import { ITicketFilter } from 'src/app/filters/ticket-filter';
import { ICompany } from 'src/app/interfaces/company';
import { ITicketView } from 'src/app/interfaces/view/ticket-view';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { NavigationService } from 'src/app/services/navigation.service';
import { TicketService } from 'src/app/services/ticket.service';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../../modules/base-component/base-component.component';
import { TicketsDataSource } from '../../operation/tickets/tickets-datasource';
import * as moment from "moment";
import { ITicket } from 'src/app/interfaces/ticket';
import { constants } from 'src/environments/environment';
import { TicketViewerComponent } from '../../operation/ticket-viewer/ticket-viewer.component';


@Component({
  selector: 'app-ticket-report',
  templateUrl: './ticket-report.component.html',
  styleUrls: ['./ticket-report.component.scss']
})
export class TicketReportComponent extends BaseComponent
  implements AfterViewInit, OnInit, OnDestroy {
  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;
  @ViewChild(MatTable) table: MatTable<ITicketView>;
  dataSource: TicketsDataSource;
  displayedColumns = [
    "ticketId",
    "actions",
    "ticketDate",
    "company",
    "product",
    "truckId",
    "grossWeight",
    "tareWeight",
    "adjust",
    "netWeight",
    "price",
    "publicScale"
  ];
  companies: Array<ICompany> = [];
  filters = {
    company: undefined,
  };
  filter: ITicketFilter = {
    entity: {
      ticketId: undefined,
      type: 1,
      status: undefined,
      companyId: undefined,
      company: undefined,
      productId: undefined,
      product: undefined,
      truckId: undefined,
      netWeight: undefined,
      tareWeight: undefined,
      grossWeight: undefined,
      adjust: undefined,
      transaction: undefined,
      price: undefined,
      publicScale: undefined,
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
    this.ticketService.filter(this.filter).subscribe((response) => {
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
        type: 1,
        status: undefined,
        companyId: undefined,
        company: undefined,
        productId: undefined,
        product: undefined,
        truckId: undefined,
        netWeight: undefined,
        tareWeight: undefined,
        grossWeight: undefined,
        adjust: undefined,
        transaction: undefined,
        price: undefined,
        publicScale: undefined,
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
      type: 1,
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
      images: [],
      form: undefined,
      products: [],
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

  public showForm(entity: ITicket) {
    this.sessionStorage.store(constants.TICKET, entity);
    this.router.navigate(["/modules/ticket"]);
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

  public checkTicketStatus(
    ticket: ITicketView,
    status: Array<number>
  ): boolean {
    return status.some((st) => {
      if (st === ticket.status) {
        return true;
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

  public exportData() {
    this.ticketService.export(this.filter).subscribe((response) => {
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