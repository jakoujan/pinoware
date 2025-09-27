import { StepperSelectionEvent } from '@angular/cdk/stepper';
import { Component, EventEmitter, Input, OnDestroy, OnInit, Output, ViewChild } from '@angular/core';
import { UntypedFormBuilder, UntypedFormControl, UntypedFormGroup, Validators } from '@angular/forms';
import { MatRadioChange } from '@angular/material/radio';
import { MatSelectChange } from '@angular/material/select';
import { MatStepper } from '@angular/material/stepper';
import { Router } from '@angular/router';
import { RxStompService } from '@stomp/ng2-stompjs';
import { Message } from '@stomp/stompjs';
import { SessionStorage } from 'ngx-webstorage';
import { forkJoin, Subject, Subscription } from 'rxjs';
import { MOVE, TICKET_TRANSACTIONS } from 'src/app/catalogs/catalogs';
import { BooleanFn, conditionalValidator, onlyNumber, totalToPayValidator } from 'src/app/helpers/validation-helpers';
import { ICameraImage } from 'src/app/interfaces/camera-image';
import { ICompany } from 'src/app/interfaces/company';
import { IForm } from 'src/app/interfaces/form';
import { IHauler } from 'src/app/interfaces/hauler';
import { IPaymentMethod, IPort, IProduct, Item } from 'src/app/interfaces/interfaces';
import { Session } from 'src/app/interfaces/session';
import { ITicket } from 'src/app/interfaces/ticket';
import { ITicketPayment } from 'src/app/interfaces/ticket-payment';
import { IVehicle } from 'src/app/interfaces/vehicle';
import { IVehicleType } from 'src/app/interfaces/vehicle-type';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { NavigationService } from 'src/app/services/navigation.service';
import { TicketService } from 'src/app/services/ticket.service';
import { constants, environment } from 'src/environments/environment';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';

@Component({
  selector: 'truck-scale-ticket',
  templateUrl: './truck-scale-ticket.component.html',
  styleUrls: ['./truck-scale-ticket.component.scss']
})
export class TruckScaleTicketComponent implements OnInit, OnDestroy {

  @ViewChild('stepper')
  stepper: MatStepper;

  @Input('ticket')
  ticket: ITicket;

  @Input('onSaveClick')
  onSaveClick: Subject<undefined>;

  @Input('form')
  form: UntypedFormGroup;

  @Output() imagesEvent = new EventEmitter<Array<ICameraImage>>();

  @SessionStorage(constants.SESSION)
  session: Session;

  companies: Array<ICompany> = [];
  vehicles: Array<IVehicle> = [];
  vehicleTypes: Array<IVehicleType> = [];
  products: Array<IProduct> = [];
  haulers: Array<IHauler> = [];
  ports: Array<IPort> = [];
  paymentMethods: Array<IPaymentMethod> = [];
  forms: Array<IForm> = [];
  images: Array<ICameraImage> = [];
  iTaken: boolean = false;
  ticketForm: UntypedFormGroup;
  weightForm: UntypedFormGroup;
  printForm: UntypedFormGroup;
  tPayment: ITicketPayment
  paymentMovement: MOVE;
  filters = {
    company: new UntypedFormControl(),
    hauler: new UntypedFormControl(),
    product: new UntypedFormControl(),
    vehicle: new UntypedFormControl(),
  }
  paymentForm: UntypedFormGroup;
  paymentsForm: UntypedFormGroup;
  showPaymentForm: boolean = false;
  payments: Array<ITicketPayment> = [];
  transactionType: Array<Item> = TICKET_TRANSACTIONS;


  displayedColumns: string[] = ['position', 'name', 'weight', 'symbol'];
  subscription: Subscription;
  subscribed: boolean = false;
  constructor(private formBuilder: UntypedFormBuilder, private router: Router, private navigationService: NavigationService,
    private catalogService: CatalogsService, private rxStompService: RxStompService, private ticketService: TicketService,
    private confirmationDialog: ConfirmationDialogService) { }

  private manualValidator: BooleanFn = (): boolean => {
    return this.weightForm.controls.status.value === 3;
  }

  private printValidator: BooleanFn = (): boolean => {
    return this.printForm.controls.print.value;
  }

  private adjustValidator: BooleanFn = (): boolean => {
    return this.weightForm.controls.applyAdjust.value;
  }

  private totalToPayIsZero: BooleanFn = (): boolean => {
    return this.totalToPay !== 0;
  }

  ngOnInit(): void {

    forkJoin(
      this.catalogService.vehicles(),
      this.catalogService.companies(),
      this.catalogService.vehicleTypes(),
      this.catalogService.products(),
      this.catalogService.haulers(),
      this.catalogService.ports(),
      this.catalogService.paymentMethods(),
      this.catalogService.forms()
    ).subscribe(([vehicles, companies, vehicleTypes, products, haulers, ports, paymentMethods, forms]) => {
      this.vehicles = vehicles;
      this.companies = companies;
      this.vehicleTypes = vehicleTypes;
      this.products = products;
      this.haulers = haulers;
      this.ports = ports;
      this.paymentMethods = paymentMethods;
      this.forms = forms;
      this.stepper.selectedIndex = 1;
    });
    let st;
    switch (this.ticket.status) {
      case 1:
        st = 2;
        break;
      case 2:
        st = 1;
        break;
    }

    this.onSaveClick.subscribe(() => {
      if (this.ticket.type === 1)
        this.save();
    });

    this.weightForm = this.formBuilder.group({
      status: [{ value: st, disabled: this.ticket.status }, Validators.required],
      tareWeight: [this.ticket.tareWeight, Validators.compose([conditionalValidator(this.manualValidator, Validators.required), onlyNumber, Validators.min(0)])],
      grossWeight: [this.ticket.grossWeight, Validators.compose([conditionalValidator(this.manualValidator, Validators.required), onlyNumber, Validators.min(0)])],
      netWeight: [this.ticket.netWeight],
      applyAdjust: [],
      type: [this.ticket.type, Validators.required],
      adjust: [{ value: 0, disabled: true }, Validators.compose([conditionalValidator(this.adjustValidator, Validators.required), onlyNumber])],
      adjustType: [{ value: 1, disabled: true }]
    });

    this.ticketForm = this.formBuilder.group({
      company: [this.ticket.company, Validators.required],
      product: [this.ticket.product, Validators.required],
      purchaseOrder: [this.ticket.purchaseOrder],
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
      imagesFromCamera: [this.ticket.images],
      charged: [this.ticket.charged],
      form: [this.ticket.form, conditionalValidator(this.printValidator, Validators.required)]
    });

    this.paymentsForm = this.formBuilder.group({
      payments: [undefined]
    });

    this.form.addControl('weight', this.weightForm);
    this.form.addControl('ticket', this.ticketForm);
    this.form.addControl('print', this.printForm);
    this.form.addControl('payments', this.paymentsForm);

    this.showImages(this.ticket);

    if (this.ticket.status) {
      this.startCommunication(this.weightForm.controls.status.value);
    }

  }

  ngOnDestroy(): void {
    //this.onSaveClick.unsubscribe();
  }

  public mvsOnSelectionChange(event: StepperSelectionEvent) {
    if (this.isPaymentOpen && event.selectedIndex === 2) {
      this.stopCommunication()
      this.paymentsForm.get("payments").setValidators(conditionalValidator(this.totalToPayIsZero, totalToPayValidator(this.totalToPay)));
      this.paymentsForm.get("payments").setValue(this.payments);
    } else if (this.isPaymentOpen && event.selectedIndex === 1) {
      this.startCommunication(this.ticket.status);
    }
    this.setTicketData();
  }

  showImages(ticket: ITicket) {
    ticket.images.forEach(image => {
      this.images.push({
        base64Code: image.b64Image,
        description: image.name
      });
    });
  }

  public close() {
    this.router.navigate(['modules/tickets']).then(() => {
      this.navigationService.navigateById('tickets');
    });
  }

  public save() {
    this.setTicketData();
    var status = this.weightForm.controls.status.value;

    if (!this.ticket.transaction) {
      this.ticket.transaction = status;
    }

    switch (status) {
      case 1:
      case 2:
        this.ticket.status = status;
        break;
      case 3:
        this.ticket.status = 4;
    }
    this.ticketService.save(this.ticket).subscribe(response => {
      this.confirmationDialog.showConfirmationDialog(response.message).beforeClosed().subscribe(() => {
        this.close();
      });
    });
  }

  public setTicketData() {
    this.ticket.user = this.session.user;
    this.ticket.charged = this.printForm.controls.charged.value;
    this.ticket.company = this.ticketForm.controls.company.value;
    this.ticket.product = this.ticketForm.controls.product.value;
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
    this.ticket.price = this.ticketForm.controls.vehicleType.value.price;
    this.ticket.type = this.weightForm.controls.type.value;
    this.ticket.tareWeight = this.weightForm.controls.tareWeight.value;
    this.ticket.grossWeight = this.weightForm.controls.grossWeight.value;
    this.ticket.netWeight = this.weightForm.controls.netWeight.value;
    this.ticket.form = this.printForm.controls.form.value;
    this.ticket.payments = this.payments;

    if (this.weightForm.controls.applyAdjust.value) {
      this.ticket.applyAdjust = this.weightForm.controls.applyAdjust.value;
      this.ticket.adjust = this.weightForm.controls.adjust.value;
      this.ticket.adjustType = this.weightForm.controls.adjustType.value;
    } else {
      this.ticket.applyAdjust = false;
      this.ticket.adjust = 0;
      this.ticket.adjustType = 0;
    }


    if (this.ticket.tareWeight && !!this.ticket.grossWeight) {
      this.ticket.outputDate = new Date();
      this.ticket.status = 4;
      this.ticket.close = true;
    } else {
      this.ticket.close = false;
    }

    this.ticket.print = this.printForm.controls.print.value;
    this.ticket.copies = this.printForm.controls.copies.value;
  }

  compare(val1, val2) {
    return val1 && val2 ? val1.id === val2.id : false;
  }

  get filteredVehicles(): Array<IVehicle> {
    if (this.filters.vehicle.value) {
      return this.vehicles.filter(vehicle => {
        return (vehicle.plates + vehicle.id + vehicle.description + vehicle.driver).toLowerCase().indexOf(this.filters.vehicle.value.toLowerCase()) >= 0;
      });
    } else {
      return this.vehicles;
    }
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
        return product.largeDescription.toLowerCase().indexOf(this.filters.product.value.toLowerCase()) >= 0;
      });
    } else {
      return this.products;
    }
  }

  get manual(): boolean {
    return this.weightForm.get('status').value !== 3;
  }

  public vehicleChange(event: MatSelectChange) {
    if (event.value) {
      const vehicle: IVehicle = event.value;

      this.ticketForm.get('truckId').setValue(vehicle.plates);
      this.ticketForm.get('vehicleType').setValue(vehicle.vehicleType);
      this.ticketForm.get('operator').setValue(vehicle.driver);
      this.ticketForm.get('operator').setValue(vehicle.driver);
      this.weightForm.get('tareWeight').setValue(vehicle.weight);
      this.weightForm.get('status').setValue(2);
      this.ticket.status = 3;
      this.ticket.tareWeight = vehicle.weight;
      if (this.subscription) {
        this.subscription.unsubscribe();
      }
      this.startCommunication(2);

    }
  }

  public weightTypeValueChange(event: MatRadioChange) {
    if (this.subscription) {
      this.subscription.unsubscribe();
    }
    this.startCommunication(event.value);
  }

  private getImagesFromCamera() {
    this.ticketService.imagesFromCameras(this.ticket.port.id).subscribe(response => {
      response.fields.images.forEach(image => {
        this.ticket.images.push({
          id: undefined,
          name: image.description,
          path: undefined,
          b64Image: image.base64Code,
          description: image.description
        });
        this.images.push(image);
        this.printForm.controls.imagesFromCamera.setValue(this.ticket.images);
        this.iTaken = true;
      });
      this.imagesEvent.emit(this.images);
    });
  }

  private stopCommunication() {
    if (this.subscription) {
      this.subscription.unsubscribe();
      this.subscribed = false;
    }
  }

  private startCommunication(status) {
    if (!this.subscribed) {
      this.subscribed = true;
      const topic = this.buildTopic(environment.websocket.topicPrefix, this.ticket.port.hash);
      this.subscription = this.rxStompService.watch(topic).subscribe((message: Message) => {
        const response = JSON.parse(message.body);
        if (!response.code) {
          switch (status) {
            case 1:
              this.weightForm.controls.tareWeight.setValue(response.value);
              this.weightForm.controls.grossWeight.setValue(this.ticket.grossWeight);
              this.calculate();
              break;
            case 2:
              this.weightForm.controls.grossWeight.setValue(response.value);
              this.weightForm.controls.tareWeight.setValue(this.ticket.tareWeight);
              this.calculate();
              break;
            case 3:
              this.stopCommunication();
          }
        }

      });
      const configurator = {
        port: this.ticket.port,
        topic: topic
      };
      const v = JSON.stringify(configurator);
      this.rxStompService.publish({ destination: environment.websocket.destination, body: v });
      if (!this.iTaken) {
        this.getImagesFromCamera();
      }
    }
  }

  public calculate() {
    const gross = this.weightForm.controls.grossWeight.value;
    const tare = this.weightForm.controls.tareWeight.value;
    let net = 0;
    // if (gross !== 0 && tare !== 0) {
    net = gross - tare;
    //}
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
    const v = parseFloat((isNaN(net) ? undefined : net.toFixed(2)));

    this.weightForm.controls.netWeight.setValue(v >= 0 ? v : undefined);
  }

  private buildTopic(prefix: string, hash: string) {
    return prefix + '/' + hash;
  }

  public get isPaymentOpen(): boolean {
    return this.ticket.status !== undefined;
  }

  public addPayment() {
    const maxPayment = this.totalToPay - this.remainingPayment();
    this.paymentForm = this.formBuilder.group({
      paymentMethod: [undefined, Validators.required],
      observations: [undefined],
      amount: [undefined, Validators.compose([onlyNumber, Validators.required, Validators.max(maxPayment)])],
    });
    this.paymentMovement = MOVE.NEW;
    this.showPaymentForm = true;
  }

  public get totalToPay(): number {
    if (this.weightForm.controls.type.value) {
      const weight: number = this.weightForm.controls.netWeight.value;
      const product: IProduct = this.ticketForm.controls.product.value;
      if (weight && product) {
        var price = this.weightForm.controls.type.value === 1 ? product.salePrice : product.purchasePrice;
        return parseFloat((price * weight).toFixed(3))
      }
    }
    return 0;
  }

  public savePayment() {
    if (this.paymentMovement === MOVE.NEW) {
      const payment: ITicketPayment = {
        id: undefined,
        amount: this.paymentForm.get("amount").value,
        observations: this.paymentForm.get("observations").value,
        paymentMethod: this.paymentForm.get("paymentMethod").value,
        remaining: undefined
      };
      this.payments.push(payment);
    } else {
      this.tPayment.amount = this.paymentForm.get("amount").value;
      this.tPayment.observations = this.paymentForm.get("observations").value;
      this.tPayment.paymentMethod = this.paymentForm.get("paymentMethod").value;
    }
    this.processRemaining();
    this.paymentsForm.get("payments").setValue(this.payments);
    this.showPaymentForm = false;
  }

  private processRemaining() {
    let remaining: number = this.totalToPay;
    this.payments.forEach(payment => {
      remaining -= payment.amount
      payment.remaining = remaining;
    });
  }

  public editPayment(payment: ITicketPayment) {
    this.tPayment = payment;
    this.paymentMovement = MOVE.EDIT;
    const remaining: number = this.totalToPay - this.remainingPayment() + +payment.amount;
    this.paymentForm = this.formBuilder.group({
      paymentMethod: [payment.paymentMethod, Validators.required],
      observations: [payment.observations],
      amount: [payment.amount, Validators.compose([onlyNumber, Validators.required, Validators.max(remaining)])],
    });
    this.showPaymentForm = true;
  }

  public deletePayment(payment: ITicketPayment) {
    this.payments.splice(this.payments.indexOf(payment), 1);
    this.processRemaining();
    this.showPaymentForm = false;
  }

  public remainingPayment(): number {
    let remaining: number = 0;
    this.payments.forEach(p => {
      remaining += +p.amount;
    });
    return remaining;
  }

  public get canAddPayment(): boolean {
    return this.remainingPayment() === this.totalToPay;
  }

  get checkAdjust(): boolean {
    this.calculate();
    return !this.weightForm.controls.applyAdjust.value;
  }

  get suffix(): string {
    return this.weightForm.controls.adjustType.value === 1 ? '%' : ' Kg';
  }

  get checkPrint(): boolean {
    return !this.printForm.controls.print.value;
  }

  public formatLabel(value: number): string {
    return value + ' C';
  }

}
