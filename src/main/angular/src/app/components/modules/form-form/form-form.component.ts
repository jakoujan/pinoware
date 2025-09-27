import { Component, Inject, OnInit } from '@angular/core';
import { UntypedFormBuilder, UntypedFormGroup, Validators } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';

@Component({
  selector: 'app-form-form',
  templateUrl: './form-form.component.html',
  styleUrls: ['./form-form.component.scss']
})
export class FormFormComponent implements OnInit {
  
  form: UntypedFormGroup;
  constructor(private fb: UntypedFormBuilder, public dialogRef: MatDialogRef<FormFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData) { }

  ngOnInit(): void {
    this.form = this.fb.group({
      form: [this.data.entity.form, Validators.required],
      uri: [this.data.entity.uri, Validators.required],
    });
  }

  save() {
    this.data.entity.form = this.form.controls.form.value;
    this.data.entity.uri = this.form.controls.uri.value;
    this.dialogRef.close(this.data);
  }

  close() {
    this.dialogRef.close();
  }

}
