import { StepperSelectionEvent } from '@angular/cdk/stepper';
import { Component, EventEmitter, Input, OnDestroy, OnInit, Output } from '@angular/core';
import { UntypedFormBuilder, UntypedFormControl, UntypedFormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { RxStompService } from '@stomp/ng2-stompjs';
import { Message } from '@stomp/stompjs';
import { SessionStorage } from 'ngx-webstorage';
import { Subject, Subscription } from 'rxjs';
import { MOVE, TICKET_TRANSACTIONS } from 'src/app/catalogs/catalogs';
import { BooleanFn, conditionalValidator, onlyNumber, totalToPayValidator } from 'src/app/helpers/validation-helpers';
import { ICameraImage } from 'src/app/interfaces/camera-image';
import { ICompany } from 'src/app/interfaces/company';
import { IForm } from 'src/app/interfaces/form';
import { IPaymentMethod, IProduct, Item } from 'src/app/interfaces/interfaces';
import { Session } from 'src/app/interfaces/session';
import { ITicket, ITicketProduct } from 'src/app/interfaces/ticket';
import { ITicketPayment } from 'src/app/interfaces/ticket-payment';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { NavigationService } from 'src/app/services/navigation.service';
import { TicketService } from 'src/app/services/ticket.service';
import { constants, environment } from 'src/environments/environment';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';

export interface IProcessor {
  product: IProduct;
  transactionType: number;
}

@Component({
  selector: 'floor-scale-ticket',
  templateUrl: './floor-scale-ticket.component.html',
  styleUrls: ['./floor-scale-ticket.component.scss']
})
export class FloorScaleTicketComponent implements OnInit, OnDestroy {

  @Input('ticket')
  ticket: ITicket;

  @Input('onSaveClick')
  onSaveClick: Subject<undefined>;

  @Input('form')
  form: UntypedFormGroup;

  @Output() imagesEvent = new EventEmitter<Array<ICameraImage>>();

  @SessionStorage(constants.SESSION)
  session: Session;

  showProductForm: boolean = false;
  subscribed: boolean = false;
  showPaymentForm: boolean = false;

  subscription: Subscription;



  ticketForm: UntypedFormGroup;
  weightForm: UntypedFormGroup;
  transactionForm: UntypedFormGroup;
  paymentForm: UntypedFormGroup;
  paymentsForm: UntypedFormGroup;
  printForm: UntypedFormGroup;

  filters = {
    company: new UntypedFormControl(),
    hauler: new UntypedFormControl(),
    product: new UntypedFormControl(),
    vehicle: new UntypedFormControl(),
  }

  paymentMovement: MOVE;
  tPayment: ITicketPayment;

  processor: IProcessor = {
    product: undefined,
    transactionType: undefined
  }

  companies: Array<ICompany> = [];
  products: Array<IProduct> = [];
  payments: Array<ITicketPayment> = [];
  paymentMethods: Array<IPaymentMethod> = [];
  forms: Array<IForm> = [];
  transactionType: Array<Item> = TICKET_TRANSACTIONS;
  images: Array<ICameraImage> = [];
  iTaken: boolean = false;
  constructor(private formBuilder: UntypedFormBuilder, private catalogService: CatalogsService, private rxStompService: RxStompService,
    private ticketService: TicketService, private router: Router, private navigationService: NavigationService,
    private confirmationDialog: ConfirmationDialogService) { }


  ngOnInit(): void {

    this.catalogService.companies().subscribe(companies => this.companies = companies);
    this.catalogService.paymentMethods().subscribe(paymentMethods => this.paymentMethods = paymentMethods);
    this.catalogService.forms().subscribe(forms => this.forms = forms);

    this.onSaveClick.subscribe(() => {
      if (this.ticket.type === 2)
        this.save();
    });

    this.ticketForm = this.formBuilder.group({
      company: [this.ticket.company, Validators.required],
      purchaseOrder: [this.ticket.purchaseOrder],
      operator: [this.ticket.operator, Validators.required],
      driverLicenseCode: [this.ticket.driverLicenseCode],
      observation: [this.ticket.observation]
    });

    this.transactionForm = this.formBuilder.group({
      type: [undefined, Validators.required],
      productCount: [undefined, Validators.compose([Validators.min(1), Validators.required])],
    });

    this.weightForm = this.formBuilder.group({
      product: [undefined, Validators.required],
      weight: [undefined, Validators.compose([onlyNumber, Validators.required, Validators.min(0)])],
      amount: [undefined, Validators.compose([onlyNumber, Validators.required, Validators.min(0)])],
    });

    this.paymentsForm = this.formBuilder.group({
      payments: [undefined, conditionalValidator(this.totalToPayIsZero, totalToPayValidator(this.totalToPay))]
    });

    this.weightForm.get('product').valueChanges.subscribe((value: IProduct) => {
      if (value) {
        this.startCommunication();
        this.processor.product = value;
      }
    });

    this.printForm = this.formBuilder.group({
      print: [true],
      copies: [1, Validators.compose([Validators.min(1), Validators.max(10)])],
      imagesFromCamera: [this.ticket.images],
      charged: [this.ticket.charged],
      form: [this.ticket.form, conditionalValidator(this.printValidator, Validators.required)]
    });

    this.form.addControl('weight', this.weightForm);
    this.form.addControl('ticket', this.ticketForm);
    this.form.addControl('print', this.printForm);
    this.form.addControl('payments', this.paymentsForm);

    this.transactionForm.get('type').valueChanges.subscribe((type: number) => {
      if (this.ticket.products.length >= 1) {
        this.ticket.products.forEach(p => {
          p.amount = ((type === 1 ? p.product.salePrice : p.product.purchasePrice)) * p.weight;
        })
      }
    });


  }

  ngOnDestroy(): void {
    //this.onSaveClick.unsubscribe();
  }

  public mvsOnSelectionChange(event: StepperSelectionEvent) {
    console.log(event.selectedIndex);
    if (event.selectedIndex === 2) {
      this.stopCommunication();
      this.paymentsForm.get("payments").setValidators(conditionalValidator(this.totalToPayIsZero, totalToPayValidator(this.totalToPay)));
      this.paymentsForm.get("payments").setValue(this.payments);
    } else if (event.selectedIndex === 1) {
      this.startCommunication();
    }
    this.setTicketData();
  }

  private totalToPayIsZero: BooleanFn = (): boolean => {
    return this.totalToPay !== 0;
  }

  private buildTopic(prefix: string, hash: string) {
    return prefix + '/' + hash;
  }

  private printValidator: BooleanFn = (): boolean => {
    return this.printForm.controls.print.value;
  }

  private startCommunication() {
    if (!this.subscribed) {
      this.subscribed = true;
      const topic = this.buildTopic(environment.websocket.topicPrefix, this.ticket.port.hash);
      this.subscription = this.rxStompService.watch(topic).subscribe((message: Message) => {
        const response = JSON.parse(message.body);
        const weight = response.value;
        this.weightForm.get('weight').setValue(weight);
        let amount = 0;
        if (this.processor.product) {
          amount = ((this.processor.transactionType == 1 ? this.processor.product.salePrice : this.processor.product.purchasePrice) ?? 0) * weight;
          this.weightForm.get('amount').setValue(amount);
        }
      });
      const configurator = {
        port: this.ticket.port,
        topic: topic
      };
      const v = JSON.stringify(configurator);
      this.rxStompService.publish({ destination: environment.websocket.destination, body: v });
    }
  }

  private stopCommunication() {
    if (this.subscription) {
      this.subscription.unsubscribe();
      this.subscribed = false;
    }
  }

  public get canAddProducts(): boolean {
    this.processor.transactionType = this.transactionForm.get('type').value;
    return this.transactionForm.get('type').value ? false : true;
  }

  public get canAddPayment(): boolean {
    return this.remainingPayment() === this.totalToPay;
  }

  public addProduct() {
    this.catalogService.products().subscribe(products => {
      this.products = products;
      this.weightForm.get('amount').setValue(undefined);
      this.weightForm.get('product').setValue(undefined);
      this.weightForm.get('weight').setValue(undefined);
      this.processor = {
        product: undefined,
        transactionType: undefined
      };
      this.showProductForm = true;
    });
  }

  public addProductToTicket() {
    this.ticket.products.push({
      id: undefined,
      amount: this.weightForm.get('amount').value,
      product: this.weightForm.get('product').value,
      weight: this.weightForm.get('weight').value,
      weightPosition: this.ticket.products.length + 1
    });
    this.showProductForm = false;
    this.transactionForm.get('productCount').setValue(this.ticket.products.length);
    this.getImagesFromCamera();
  }

  public deleteProduct(product: ITicketProduct) {
    const i = this.ticket.products.indexOf(product);
    this.ticket.products.splice(i, 1);
    this.transactionForm.get('productCount').setValue(this.ticket.products.length);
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

  public get totalToPay(): number {
    if (this.ticket.products.length) {
      return parseFloat(this.ticket.products.reduce((a, b) => {
        return {
          amount: a.amount + b.amount,
          id: undefined,
          product: undefined,
          weight: undefined,
          weightPosition: undefined
        };
      }).amount.toFixed(3));
    }
    return 0;
  }

  public remainingPayment(): number {
    let remaining: number = 0;
    this.payments.forEach(p => {
      remaining += +p.amount;
    });
    return remaining;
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

  private processRemaining() {
    let remaining: number = this.totalToPay;
    this.payments.forEach(payment => {
      remaining -= payment.amount
      payment.remaining = remaining;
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

  get filteredProducts(): Array<IProduct> {
    if (this.filters.product.value) {
      return this.products.filter(product => {
        return product.largeDescription.toLowerCase().indexOf(this.filters.product.value.toLowerCase()) >= 0;
      });
    } else {
      return this.products;
    }
  }

  get checkPrint(): boolean {
    return !this.printForm.controls.print.value;
  }

  public formatLabel(value: number): string {
    return value + ' C';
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

  public save() {
    this.setTicketData();
    this.ticketService.save(this.ticket).subscribe(response => {
      this.confirmationDialog.showConfirmationDialog(response.message).beforeClosed().subscribe(() => {
        this.close();
      });
    });
  }

  private setTicketData() {
    const gross = parseFloat(this.ticket.products.reduce((a, b) => {
      return {
        amount: undefined,
        id: undefined,
        product: undefined,
        weight: a.weight + a.weight,
        weightPosition: undefined
      }
    }).weight.toFixed(3));
    this.ticket.user = this.session.user;
    this.ticket.publicScale = false;
    this.ticket.charged = true;
    this.ticket.transaction = this.transactionForm.get('type').value;
    this.ticket.company = this.ticketForm.controls.company.value;
    this.ticket.purchaseOrder = this.ticketForm.controls.purchaseOrder.value;
    this.ticket.observation = this.ticketForm.controls.observation.value;
    this.ticket.tareWeight = 0;
    this.ticket.grossWeight = gross;
    this.ticket.netWeight = gross;
    this.ticket.form = this.printForm.controls.form.value;
    this.ticket.payments = this.payments;
    this.ticket.applyAdjust = false;
    this.ticket.adjust = 0;
    this.ticket.adjustType = 0;
    this.ticket.inputDate = new Date();
    this.ticket.outputDate = new Date();
    this.ticket.status = 4;
    this.ticket.close = true;
    this.ticket.price = 0;
    this.ticket.print = this.printForm.controls.print.value;
    this.ticket.copies = this.printForm.controls.copies.value;
  }

  public close() {
    this.router.navigate(['modules/tickets']).then(() => {
      this.navigationService.navigateById('tickets');
    });
  }

  compare(val1, val2) {
    return val1 && val2 ? val1.id === val2.id : false;
  }

}
