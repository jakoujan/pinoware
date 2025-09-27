import { Component, Inject, OnInit, AfterViewInit } from '@angular/core';
import { UntypedFormBuilder, Validators, UntypedFormGroup } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { ICamera, IPort } from 'src/app/interfaces/interfaces';
import { CameraService } from 'src/app/services/camera.service';
import { CatalogsService } from 'src/app/services/catalogs.service';

@Component({
  selector: 'app-camera-form',
  templateUrl: './camera-form.component.html',
  styleUrls: ['./camera-form.component.scss']
})
export class CameraFormComponent implements OnInit {
  form: UntypedFormGroup;
  camera: ICamera;
  ports: Array<IPort> = [];
  constructor(private fb: UntypedFormBuilder, public dialogRef: MatDialogRef<CameraFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private catalogService: CatalogsService) { }

  ngOnInit(): void {
    this.catalogService.ports().subscribe(ports => this.ports = ports);

    this.camera = this.data.entity;

    this.form = this.fb.group({
      description: [this.camera.description, Validators.required],
      port: [this.camera.port, Validators.required],
      host: [this.camera.host, Validators.required],
      password: [this.camera.password, Validators.required],
      //securityType: [this.camera.securityType, Validators.required],
      url: [this.camera.url, Validators.required],
      username: [this.camera.username, Validators.required],
    });
  }

  save() {
    this.camera.description = this.form.get('description').value;
    this.camera.port = this.form.get('port').value;
    this.camera.host = this.form.get('host').value;
    this.camera.password = this.form.get('password').value;
    this.camera.securityType = 1;
    this.camera.url = this.form.get('url').value;
    this.camera.username = this.form.get('username').value;
    this.dialogRef.close(this.camera);
  }

  close() {
    this.dialogRef.close();
  }

  compare(val1, val2) {
    return val1.id === val2.id;
  }
}
