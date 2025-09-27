import { Component, OnInit } from "@angular/core";
import { UntypedFormGroup, UntypedFormBuilder, Validators } from "@angular/forms";
import { ConfigurationService } from "src/app/services/configuration.service";
import { IConfiguration, ITicketData, ISmtp, ICameraConfiguration, IOdooConfiguration } from "src/app/interfaces/configuration";
import { MatSnackBar } from "@angular/material/snack-bar";
import { CatalogsService } from "src/app/services/catalogs.service";
import { ITicketType } from "src/app/interfaces/ticket-type";
import { IActivation } from "src/app/interfaces/activation";
import { IData } from "src/app/interfaces/data";
import { SerialPortData } from '../../serial/serial-port-data';
import { ISerialPortItem } from '../../serial/serial-port-item';
import { ISerialPortConfig } from '../../serial/serial-port-config';
import { BooleanFn, conditionalValidator, onlyNumber } from 'src/app/helpers/validation-helpers';
import { MatCheckboxChange } from '@angular/material/checkbox';
import { IResponse } from "src/app/interfaces/response";

@Component({
  selector: "app-configuration",
  templateUrl: "./configuration.component.html",
  styleUrls: ["./configuration.component.scss"],
})
export class ConfigurationComponent implements OnInit {
  generalForm: UntypedFormGroup;
  ticketForm: UntypedFormGroup;
  smtpForm: UntypedFormGroup;
  cameraForm: UntypedFormGroup;
  odooForm: UntypedFormGroup;
  printers: Array<string> = [];
  printerTypes: Array<ITicketType> = [];
  activationForm: UntypedFormGroup;
  activation: IActivation;

  baudrates: Array<number> = SerialPortData.BAUDRATES;
  databits: Array<number> = SerialPortData.DATABITS;
  parities: Array<ISerialPortItem> = SerialPortData.PARITY;
  stopbits: Array<ISerialPortItem> = SerialPortData.STOPBITS;
  constructor(
    private formBuilder: UntypedFormBuilder,
    private configurationServices: ConfigurationService,
    private snackBar: MatSnackBar,
    private catalogsService: CatalogsService
  ) { }

  ngOnInit(): void {
    this.catalogsService
      .printers()
      .subscribe((printers) => (this.printers = printers));
    this.catalogsService
      .printerTypes()
      .subscribe((printerTypes) => (this.printerTypes = printerTypes));

    this.configurationServices.load().subscribe((response) => {
      const ticket: ITicketData = response.fields.configuration.ticket;
      const smtp: ISmtp = response.fields.configuration.smtp;
      const portConfig: ISerialPortConfig = response.fields.configuration.serialPrintConfig;
      const cameraConfig: ICameraConfiguration = response.fields.configuration.cameraConfig;
      const odooConfig: IOdooConfiguration = response.fields.configuration.odooConfig;

      this.activation = response.fields.activation;

      this.ticketForm.controls.type.setValue(ticket.type);
      this.ticketForm.controls.printer.setValue(ticket.printer);
      this.ticketForm.controls.template.setValue(ticket.template);
      this.ticketForm.controls.logoPath.setValue(ticket.logoPath);
      this.ticketForm.controls.bussinesName.setValue(ticket.bussinesName);
      this.ticketForm.controls.address.setValue(ticket.address);

      this.ticketForm.controls.name.setValue(portConfig.name);
      this.ticketForm.controls.baudrate.setValue(portConfig.baudRate);
      this.ticketForm.controls.parity.setValue(portConfig.parity);
      this.ticketForm.controls.databits.setValue(portConfig.dataBits);
      this.ticketForm.controls.stopbits.setValue(portConfig.stopBits);

      this.smtpForm.controls.send.setValue(smtp.send);
      this.smtpForm.controls.host.setValue(smtp.host);
      this.smtpForm.controls.user.setValue(smtp.user);
      this.smtpForm.controls.password.setValue(smtp.password);
      this.smtpForm.controls.port.setValue(smtp.port);
      this.smtpForm.controls.authentication.setValue(smtp.authentication);
      this.smtpForm.controls.startTLSEnable.setValue(smtp.startTLSEnable);

      this.activationForm.controls.key.setValue(this.activation.key);
      this.activationForm.controls.serial.setValue(this.activation.serial);
      this.activationForm.controls.license.setValue(this.activation.license);

      this.cameraForm.controls.width.setValue(cameraConfig.width);
      this.cameraForm.controls.height.setValue(cameraConfig.height);

      this.odooForm.controls.endpoint.setValue(odooConfig.endpoint);
      this.odooForm.controls.active.setValue(odooConfig.active);
      this.odooForm.controls.hash.setValue(odooConfig.hash);
      this.odooForm.controls.endpoint.updateValueAndValidity();
    });

    this.activationForm = this.formBuilder.group({
      method: [1, Validators.required],
      serial: [undefined, Validators.required],
      key: [undefined, Validators.required],
      license: [undefined],
    });

    this.smtpForm = this.formBuilder.group({
      send: [false],
      host: ["", Validators.required],
      user: ["", Validators.required],
      password: ["", Validators.required],
      port: ["", Validators.required],
      authentication: ["", Validators.required],
      startTLSEnable: ["", Validators.required],
    });
    this.ticketForm = this.formBuilder.group({
      type: ["", Validators.required],
      printer: ["", Validators.required],
      template: ["", Validators.required],
      logoPath: ["", Validators.required],
      bussinesName: ["", Validators.required],
      address: ["", Validators.required],
      name: [undefined, Validators.required],
      baudrate: [undefined, Validators.required],
      parity: [undefined, Validators.required],
      databits: [undefined, Validators.required],
      stopbits: [undefined, Validators.required]
    });

    this.cameraForm = this.formBuilder.group({
      width: [undefined, Validators.compose([Validators.required, onlyNumber, Validators.min(600), Validators.max(2400)])],
      height: [undefined, Validators.compose([Validators.required, onlyNumber, Validators.min(300), Validators.max(2400)])]
    });

    this.odooForm = this.formBuilder.group({
      active: [undefined],
      endpoint: [undefined, conditionalValidator(this.useOdooActive, Validators.required)],
      hash: [undefined, conditionalValidator(this.useOdooActive, Validators.required)]
    });

    this.generalForm = this.formBuilder.group({
      ticket: this.ticketForm,
      smtpForm: this.smtpForm,
      odooForm: this.odooForm
    });
  }

  public odooActive(event: MatCheckboxChange) {
    this.odooForm.controls.endpoint.markAsTouched();
    this.odooForm.controls.hash.markAsTouched();
    this.odooForm.controls.endpoint.updateValueAndValidity();
    this.odooForm.controls.hash.updateValueAndValidity();
  }

  public useOdooActive: BooleanFn = (): boolean => {
    return this.odooForm.controls.active.value;
  }

  public get checkPrinter(): boolean {
    return this.ticketForm.controls.printer.value !== 'Serial';
  }

  public save() {
    const configuration: IConfiguration = {
      ticket: {
        printer: this.ticketForm.controls.printer.value,
        template: this.ticketForm.controls.template.value,
        logoPath: this.ticketForm.controls.logoPath.value,
        bussinesName: this.ticketForm.controls.bussinesName.value,
        address: this.ticketForm.controls.address.value,
        type: this.ticketForm.controls.type.value,
      },
      smtp: {
        send: this.smtpForm.controls.send.value,
        host: this.smtpForm.controls.host.value,
        user: this.smtpForm.controls.user.value,
        password: this.smtpForm.controls.password.value,
        port: this.smtpForm.controls.port.value,
        authentication: this.smtpForm.controls.authentication.value,
        startTLSEnable: this.smtpForm.controls.startTLSEnable.value,
      },
      serialPrintConfig: {
        name: this.ticketForm.controls.name.value,
        baudRate: this.ticketForm.controls.baudrate.value,
        parity: this.ticketForm.controls.parity.value,
        dataBits: this.ticketForm.controls.databits.value,
        stopBits: this.ticketForm.controls.stopbits.value,
      },
      cameraConfig: {
        height: this.cameraForm.controls.height.value,
        width: this.cameraForm.controls.width.value,
      },
      odooConfig: {
        active: this.odooForm.controls.active.value,
        endpoint: this.odooForm.controls.endpoint.value,
        hash: this.odooForm.controls.hash.value
      }
    };
    this.configurationServices.save(configuration).subscribe((response) => {
      if (response.status === "OK") {
        const snacBarRef = this.snackBar.open(response.message, "Descartar", {
          duration: 3500,
        });
      }
    });
  }

  compare(val1, val2) {
    return val1.id === val2.id;
  }

  get activationStatus(): string {
    if (this.activation) {
      switch (this.activation.status) {
        case 10:
          return "Sistema en fase de prueba";
        case 0:
          return "Fase de prueba terminado";
        case 100:
          return "Sistema activado";
      }
    }
    return "";
  }

  get showActivationForm(): boolean {
    return this.activation ? this.activation.status !== 100 : false;
  }

  public activate() {
    const data: IData = {
      key: this.activationForm.controls.key.value,
      serial: this.activationForm.controls.serial.value,
    };

    this.configurationServices.activate(data).subscribe((response: IResponse) => {
      this.activation = response.fields.activation;
    });
  }
}
