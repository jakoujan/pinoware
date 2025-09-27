import { Component, Inject, OnInit, AfterViewInit } from '@angular/core';
import { UntypedFormBuilder, Validators, UntypedFormGroup } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { PortService } from 'src/app/services/port.service';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { SerialPortData } from '../../serial/serial-port-data';
import { ISerialPortItem } from '../../serial/serial-port-item';
import { validIp, onlyNumber, } from "src/app/helpers/validation-helpers";
import { Item } from 'src/app/interfaces/interfaces';
import { PORT_TYPE, SCALE_TYPE } from 'src/app/catalogs/catalogs';

@Component({
  selector: 'app-port-form',
  templateUrl: './port-form.component.html',
  styleUrls: ['./port-form.component.scss']
})
export class PortFormComponent implements OnInit, AfterViewInit {
  form: UntypedFormGroup;
  ethernetForm: UntypedFormGroup;
  serialForm: UntypedFormGroup;

  baudrates: Array<number> = SerialPortData.BAUDRATES;
  databits: Array<number> = SerialPortData.DATABITS;
  parities: Array<ISerialPortItem> = SerialPortData.PARITY;
  stopbits: Array<ISerialPortItem> = SerialPortData.STOPBITS;

  types: Array<Item> = PORT_TYPE;
  scaleTypes: Array<Item> = SCALE_TYPE;

  constructor(private fb: UntypedFormBuilder, public dialogRef: MatDialogRef<PortFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private portService: PortService, private catalogService: CatalogsService) { }

  ngOnInit(): void {

    this.ethernetForm = this.fb.group({
      ipAddress: [this.data.entity.ipAddress, Validators.compose([validIp, Validators.required])],
      port: [this.data.entity.port, Validators.compose([Validators.required, onlyNumber, Validators.min(0), Validators.max(9999)])],
    });
    this.serialForm = this.fb.group({
      name: [this.data.entity.name, Validators.required],
      baudrate: [this.data.entity.baudrate, Validators.required],
      parity: [this.data.entity.parity, Validators.required],
      databits: [this.data.entity.databits, Validators.required],
      stopbits: [this.data.entity.stopbits, Validators.required]
    });

    this.form = this.fb.group({
      description: [this.data.entity.description, Validators.required],
      type: [this.data.entity.type, Validators.required],
      scaleType: [this.data.entity.scaleType, Validators.required],
      mtType: [this.data.entity.mtType]
    });

    this.form.controls.type.valueChanges.subscribe(value => {
      if (value === 1) {
        this.form.addControl('serial', this.serialForm);
        this.form.removeControl('ethernet');
      } else if (value === 2) {
        this.form.addControl('ethernet', this.ethernetForm);
        this.form.removeControl('serial');
      }
    });
  }

  ngAfterViewInit() {

  }

  save() {
    const value = this.form.controls.type.value;
    if (value === 1) {
      this.data.entity.name = this.serialForm.controls.name.value;
      this.data.entity.baudrate = this.serialForm.controls.baudrate.value;
      this.data.entity.parity = this.serialForm.controls.parity.value;
      this.data.entity.databits = this.serialForm.controls.databits.value;
      this.data.entity.stopbits = this.serialForm.controls.stopbits.value;
    } else if (value === 2) {
      this.data.entity.ipAddress = this.ethernetForm.controls.ipAddress.value;
      this.data.entity.port = this.ethernetForm.controls.port.value;
    }
    this.data.entity.description = this.form.controls.description.value;
    this.data.entity.type = this.form.controls.type.value;
    this.data.entity.scaleType = this.form.controls.scaleType.value;
    this.data.entity.mtType = this.form.controls.mtType.value;
    this.dialogRef.close(this.data);
  }

  checkType(value: number): boolean {
    return this.form.controls.type.value ? this.form.controls.type.value === value : false;
  }

  close() {
    this.dialogRef.close();
  }

  compare(val1, val2) {
    return val1.id === val2.id;
  }

}
