import { Component, OnInit, ViewChild, AfterViewInit } from '@angular/core';
import { UntypedFormGroup, UntypedFormBuilder, Validators, UntypedFormControl } from '@angular/forms';
import { ITicket } from 'src/app/interfaces/ticket';
import { ICompany } from 'src/app/interfaces/company';
import { Router } from '@angular/router';
import { NavigationService } from 'src/app/services/navigation.service';
import { IVehicleType } from 'src/app/interfaces/vehicle-type';
import { IHauler } from 'src/app/interfaces/hauler';
import { constants, environment } from 'src/environments/environment';
import { SessionStorage } from 'ngx-webstorage';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { forkJoin, Subscription } from 'rxjs';
import { RxStompService } from '@stomp/ng2-stompjs';
import { Message } from '@stomp/stompjs';
import { TicketService } from 'src/app/services/ticket.service';
import { Session } from 'src/app/interfaces/session';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { MatStepper } from '@angular/material/stepper';
import { IWeightType } from 'src/app/interfaces/weight-type';
import { MatSelectChange } from '@angular/material/select';
import { conditionalValidator, onlyNumber, BooleanFn } from 'src/app/helpers/validation-helpers';
import { IWeightTicket } from 'src/app/interfaces/weight-ticket';
import { StepperSelectionEvent } from '@angular/cdk/stepper';
import { ICameraImage } from 'src/app/interfaces/camera-image';
import { TRANSACTIONS } from 'src/app/catalogs/catalogs';
import { IPort, IProduct, Item } from 'src/app/interfaces/interfaces';


@Component({
  selector: 'app-ticket-multiple-form',
  templateUrl: './ticket-multiple-form.component.html',
  styleUrls: ['./ticket-multiple-form.component.scss']
})
export class TicketMultipleFormComponent implements OnInit {

  @ViewChild('stepper')
  stepper: MatStepper;

  @SessionStorage(constants.TICKET)
  ticket: ITicket;

  @SessionStorage(constants.SESSION)
  session: Session;

  companies: Array<ICompany> = [];
  vehicleTypes: Array<IVehicleType> = [];
  products: Array<IProduct> = [];
  haulers: Array<IHauler> = [];
  ports: Array<IPort> = [];
  weightTypes: Array<IWeightType> = [];
  transactions: Array<Item> = TRANSACTIONS;
  scaleForm: UntypedFormGroup;
  ticketForm: UntypedFormGroup;
  weightForm: UntypedFormGroup;
  form: UntypedFormGroup;
  printForm: UntypedFormGroup;
  filters = {
    company: new UntypedFormControl(),
    hauler: new UntypedFormControl(),
    product: new UntypedFormControl()
  }
  images: Array<ICameraImage> = [];
  subscription: Subscription;
  dataSource: Array<IWeightTicket> = [];
  displayedColumns: string[] = ['position', 'date', 'type', 'product', 'weight', 'net'];
  constructor(private formBuilder: UntypedFormBuilder, private router: Router, private navigationService: NavigationService,
    private catalogService: CatalogsService, private ticketService: TicketService, private rxStompService: RxStompService,
    private confirmationDialog: ConfirmationDialogService) { }

  ngOnInit(): void {

    forkJoin(
      this.catalogService.companies(),
      this.catalogService.vehicleTypes(),
      this.catalogService.products(),
      this.catalogService.haulers(),
      this.catalogService.ports(),
      this.catalogService.weightTypes()
    ).subscribe(([companies, vehicleTypes, products, haulers, ports, weightTypes]) => {
      this.companies = companies;
      this.vehicleTypes = vehicleTypes;
      this.products = products;
      this.haulers = haulers;
      this.ports = ports;
      this.weightTypes = weightTypes;
    });

    let type: IWeightType = undefined

    this.weightForm = this.formBuilder.group({
      weight: [undefined, Validators.compose([Validators.required, Validators.min(1)])],
      type: [type, Validators.required],
      product: [undefined, Validators.required],
      applyAdjust: [],
      adjust: [{ value: 0, disabled: true }, Validators.compose([conditionalValidator(this.adjustValidator, Validators.required), onlyNumber])],
      adjustType: [{ value: 1, disabled: true }]
    });

    this.scaleForm = this.formBuilder.group({
      port: [{ value: this.ticket.port, disabled: this.ticket.status }, Validators.required]
    });

    if (this.ticket.status) {
      this.startCommunication(this.ticket.port.hash);
    }

    this.ticketForm = this.formBuilder.group({
      company: [this.ticket.company, Validators.required],
      purchaseOrder: [this.ticket.purchaseOrder],
      product: [undefined],
      truckId: [this.ticket.truckId, Validators.required],
      operator: [this.ticket.operator, Validators.required],
      driverLicenseCode: [this.ticket.driverLicenseCode],
      source: [this.ticket.source],
      destination: [this.ticket.destination],
      trailerCode: [this.ticket.trailerCode],
      observation: [this.ticket.observation],
      vehicle: [this.ticket.vehicle],
      price: [this.ticket.price],
      vehicleType: [this.ticket.vehicleType, Validators.required],
      hauler: [this.ticket.hauler, Validators.required],
    });

    this.printForm = this.formBuilder.group({
      print: [true],
      copies: [1, Validators.compose([Validators.min(1), Validators.max(10)])],
      close: [false]
    })

    this.form = this.formBuilder.group({
      scale: this.scaleForm,
      weight: this.weightForm,
      ticket: this.ticketForm,
      print: this.printForm
    });

    this.orderWeights(this.ticket);
    this.generateDataSource(this.ticket);
    this.showImages(this.ticket);

  }
  showImages(ticket: ITicket) {
    ticket.images.forEach(image => {
      this.images.push({
        base64Code: image.b64Image,
        description: image.name
      });
    });
  }

  generateDataSource(ticket: ITicket) {
    const l = this.ticket.weights.length;
    for (let p = 0; p < l; p++) {
      const w = this.ticket.weights[p];
      if (p + 1 < l) {
        w.net = (w.weight - this.ticket.weights[p + 1].weight);
        if (w.net < 0) {
          w.net = w.net * -1;
        }
      }
      this.dataSource.push(w);
    }
  }

  private orderWeights(ticket: ITicket) {
    this.ticket.weights.sort((w1, w2) => w1.position - w2.position);
  }

  private adjustValidator: BooleanFn = (): boolean => {
    return this.weightForm.controls.applyAdjust.value;
  }

  private startCommunication(hash: string) {
    const topic = this.buildTopic(environment.websocket.topicPrefix, hash);
    this.subscription = this.rxStompService.watch(topic).subscribe((message: Message) => {
      const response = JSON.parse(message.body);
      if (!response.code) {
        this.weightForm.controls.weight.setValue(response.value);
      }
    });
    const configurator = {
      port: this.scaleForm.controls.port.value,
      topic: topic
    };
    const v = JSON.stringify(configurator);
    this.rxStompService.publish({ destination: environment.websocket.destination, body: v });
  }

  public close() {
    this.router.navigate(['modules/tickets/multiples']).then(() => {
      this.navigationService.navigateById('tickets-multiple');
    });
  }

  public scaleSelected(event: MatSelectChange) {
    const scale: IPort = event.value;
    this.startCommunication(scale.hash);
  }

  public save() {
    this.ticket.user = this.session.user;
    this.ticket.port = this.scaleForm.controls.port.value;

    this.ticket.company = this.ticketForm.controls.company.value;
    this.ticket.purchaseOrder = this.ticketForm.controls.purchaseOrder.value;
    this.ticket.truckId = this.ticketForm.controls.truckId.value;
    this.ticket.operator = this.ticketForm.controls.operator.value;
    this.ticket.driverLicenseCode = this.ticketForm.controls.driverLicenseCode.value;
    this.ticket.source = this.ticketForm.controls.source.value;
    this.ticket.destination = this.ticketForm.controls.destination.value;
    this.ticket.trailerCode = this.ticketForm.controls.trailerCode.value;
    this.ticket.observation = this.ticketForm.controls.observation.value;
    this.ticket.vehicle = this.ticketForm.controls.vehicle.value;
    this.ticket.price = this.ticketForm.controls.price.value;
    this.ticket.vehicleType = this.ticketForm.controls.vehicleType.value;
    this.ticket.hauler = this.ticketForm.controls.hauler.value;

    this.ticket.price = 0;
    this.ticket.charged = false;

    this.ticket.tareWeight = 0;
    this.ticket.grossWeight = 0;
    this.ticket.netWeight = 0;
    this.ticket.type = 2;

    if (this.weightForm.controls.applyAdjust.value) {
      this.ticket.applyAdjust = this.weightForm.controls.applyAdjust.value;
      this.ticket.adjust = this.weightForm.controls.adjust.value;
      this.ticket.adjustType = this.weightForm.controls.adjustType.value;
    } else {
      this.ticket.applyAdjust = false;
      this.ticket.adjust = 0;
      this.ticket.adjustType = 0;
    }

    this.ticket.weights.push({
      date: undefined,
      id: undefined,
      position: this.ticket.weights.length + 1,
      product: this.weightForm.get('product').value,
      type: this.weightForm.get('type').value,
      user: this.session.user,
      weight: this.weightForm.get('weight').value
    });

    this.ticket.print = this.printForm.controls.print.value;
    this.ticket.copies = this.printForm.controls.copies.value;
    this.ticket.close = this.printForm.controls.close.value;

    if (!this.ticket.close) {
      this.ticket.status = 1;
    }

    this.ticketService.save(this.ticket).subscribe(response => {
      this.confirmationDialog.showConfirmationDialog(response.message).beforeClosed().subscribe(() => {
        this.close();
      });
    });
  }

  compare(val1, val2) {
    return val1 && val2 ? val1.id === val2.id : false;
  }

  selectionChange(event: StepperSelectionEvent) {
    if (this.ticket.weights.length === 0) {
      switch (event.selectedIndex) {
        case 2:
          this.ticketService.imagesFromCameras(0).subscribe(response => {
            this.images = response.fields.images;
            this.images.forEach(image => {
              this.ticket.images.push({
                id: undefined,
                name: image.description,
                path: undefined,
                b64Image: image.base64Code,
                description: image.description
              });
            });
          });
          break;
      }
    }
  }

  get containsTare(): boolean {
    return this.ticket.weights.some(w => {
      if (w.type.id === 2) {
        this.weightForm.controls.type.setValue({
          id: 1
        });
        return true;
      }
    });
  }

  get filteredCompanies(): Array<ICompany> {
    if (this.filters.company.value) {
      return this.companies.filter(company => {
        return company.name.toLowerCase().indexOf(this.filters.company.value.toLowerCase()) >= 0;
      });
    } else {
      return this.companies;
    }
  }

  get filteredHaulers(): Array<IHauler> {
    if (this.filters.hauler.value) {
      return this.haulers.filter(hauler => {
        return hauler.name.toLowerCase().indexOf(this.filters.hauler.value.toLowerCase()) >= 0;
      });
    } else {
      return this.haulers;
    }
  }

  get filteredProducts(): Array<IProduct> {
    if (this.filters.product.value) {
      return this.products.filter(product => {
        return product.shortDescription.toLowerCase().indexOf(this.filters.product.value.toLowerCase()) >= 0;
      });
    } else {
      return this.products;
    }
  }

  get manual(): boolean {
    return this.weightForm.get('status').value !== 3;
  }


  public calculate() {
    /*const gross = this.weightForm.controls.grossWeight.value;
    const tare = this.weightForm.controls.tareWeight.value;
    let net = 0;
    if (gross !== 0 && tare !== 0) {
      net = gross - tare;
    }
    if (this.weightForm.controls.applyAdjust.value) {
      const adjust = this.weightForm.controls.adjust.value;
      switch (this.weightForm.controls.adjustType.value) {
        case 1: // porcentaje
          net = net - (net * (adjust / 100));
          break;
        case 2: // porcentaje
          net = net - adjust;
          break;
      }
    } else {
      this.weightForm.controls.adjust.setValue(0);
    }
    this.weightForm.controls.netWeight.setValue(net);*/
  }

  private buildTopic(prefix: string, hash: string) {
    return prefix + '/' + hash;
  }

  get checkAdjust(): boolean {
    this.calculate();
    return !this.weightForm.controls.applyAdjust.value;
  }

  get suffix(): string {
    return this.weightForm.controls.adjustType.value === 1 ? '%' : ' Kg';
  }

  public formatLabel(value: number): string {
    return value + ' C';
  }
}
