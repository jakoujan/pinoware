import { Component, Inject, OnInit, AfterViewInit } from '@angular/core';
import { UntypedFormBuilder, Validators, UntypedFormGroup } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { HaulerService } from 'src/app/services/hauler.service';
import { CatalogsService } from 'src/app/services/catalogs.service';

@Component({
  selector: 'app-hauler-form',
  templateUrl: './hauler-form.component.html',
  styleUrls: ['./hauler-form.component.scss']
})
export class HaulerFormComponent implements OnInit, AfterViewInit {
  form: UntypedFormGroup;
  constructor(private fb: UntypedFormBuilder, public dialogRef: MatDialogRef<HaulerFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private haulerService: HaulerService, private catalogService: CatalogsService) { }

  ngOnInit(): void {

    this.form = this.fb.group({
      name: [this.data.entity.name, Validators.required],
      description: [this.data.entity.description],
    });
  }

  ngAfterViewInit() {

  }

  save() {
    this.data.entity.name = this.form.controls.name.value;
    this.data.entity.description = this.form.controls.description.value;
    this.dialogRef.close(this.data);
  }

  close() {
    this.dialogRef.close();
  }
}
