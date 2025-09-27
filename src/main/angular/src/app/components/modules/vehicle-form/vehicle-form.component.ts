import { Component, Inject, OnInit, AfterViewInit } from '@angular/core';
import { UntypedFormBuilder, Validators, UntypedFormGroup } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { VehicleService } from 'src/app/services/vehicle.service';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { IVehicleType } from 'src/app/interfaces/vehicle-type';

@Component({
  selector: 'app-vehicle-form',
  templateUrl: './vehicle-form.component.html',
  styleUrls: ['./vehicle-form.component.scss']
})
export class VehicleFormComponent implements OnInit, AfterViewInit {
  form: UntypedFormGroup;
  types: Array<IVehicleType> = [];
  constructor(private fb: UntypedFormBuilder, public dialogRef: MatDialogRef<VehicleFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private catalogService: CatalogsService) { }

  ngOnInit(): void {
    this.catalogService.vehicleTypes().subscribe(types => this.types = types);
    this.form = this.fb.group({
      description: [this.data.entity.description, Validators.required],
      plates: [this.data.entity.plates, Validators.required],
      driver: [this.data.entity.driver],
      observations: [this.data.entity.observations],
      weight: [this.data.entity.weight, Validators.required],
      vehicleType: [this.data.entity.vehicleType, Validators.required],
    });
  }

  ngAfterViewInit() {

  }

  save() {
    this.data.entity.description = this.form.controls.description.value;
    this.data.entity.plates = this.form.controls.plates.value;
    this.data.entity.driver = this.form.controls.driver.value;
    this.data.entity.observations = this.form.controls.observations.value;
    this.data.entity.weight = this.form.controls.weight.value;
    this.data.entity.vehicleType = this.form.controls.vehicleType.value;

    this.dialogRef.close(this.data);
  }

  close() {
    this.dialogRef.close();
  }

  compare(val1, val2) {
    return val1.id === val2.id;
  }
}
