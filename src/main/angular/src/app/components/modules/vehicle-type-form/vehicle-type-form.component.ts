import { Component, Inject, OnInit, AfterViewInit } from '@angular/core';
import { UntypedFormBuilder, Validators, UntypedFormGroup } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { VehicleService } from 'src/app/services/vehicle.service';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { IVehicleType } from 'src/app/interfaces/vehicle-type';
import { VehicleTypeService } from 'src/app/services/vehicle-type.service';


@Component({
  selector: 'app-vehicle-type-form',
  templateUrl: './vehicle-type-form.component.html',
  styleUrls: ['./vehicle-type-form.component.scss']
})
export class VehicleTypeFormComponent implements OnInit {

  form: UntypedFormGroup;
  
  constructor(private fb: UntypedFormBuilder, public dialogRef: MatDialogRef<VehicleTypeFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData) { }

  ngOnInit(): void {
    
    this.form = this.fb.group({
      description: [this.data.entity.description, Validators.required],
      price: [this.data.entity.price, Validators.required],
    });
  }

  ngAfterViewInit() {

  }

  save() {
    this.data.entity.description = this.form.controls.description.value;
    this.data.entity.price = this.form.controls.price.value;
    this.dialogRef.close(this.data);
  }

  close() {
    this.dialogRef.close();
  }

}
