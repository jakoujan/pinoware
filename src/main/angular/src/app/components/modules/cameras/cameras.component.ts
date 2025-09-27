import { AfterViewInit, Component, OnInit, ChangeDetectorRef, OnDestroy } from '@angular/core';
import { CameraService } from 'src/app/services/camera.service';
import { MatDialog } from '@angular/material/dialog';
import { CameraFormComponent } from '../camera-form/camera-form.component';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../base-component/base-component.component';
import { NavigationService } from 'src/app/services/navigation.service';
import { ICamera } from 'src/app/interfaces/interfaces';
import { ICameraFilter } from 'src/app/filters/filter';

@Component({
  selector: 'app-cameras',
  templateUrl: './cameras.component.html',
  styleUrls: ['./cameras.component.scss']
})
export class CamerasComponent extends BaseComponent implements AfterViewInit, OnInit, OnDestroy {

  cameras: Array<ICamera> = [];
  filter: ICameraFilter = {
    entity: {
      id: undefined,
      port: undefined,
      description: undefined,
      host: undefined,
      url: undefined,
      securityType: undefined,
      username: undefined,
      password: undefined
    },
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }

  constructor(
    private cameraService: CameraService,
    private changeDetectorRefs: ChangeDetectorRef,
    private dialog: MatDialog,
    private snackBar: MatSnackBar,
    private confirmationDialogService: ConfirmationDialogService,
    protected navigationService: NavigationService) {
    super(navigationService);
  }
  ngOnDestroy(): void {
    super.destroy();
  }

  ngOnInit() {
    this.setFilter();
  }

  ngAfterViewInit() {
  }

  public setFilter() {
    this.cameraService.filter(this.filter).subscribe(response => {
      this.cameras = response.fields.data;
    })
  }

  toggleSearchBar() {
    this.filter.hidden = !this.filter.hidden;
    this.filter.entity = {
      id: undefined,
      port: undefined,
      description: undefined,
      host: undefined,
      url: undefined,
      securityType: undefined,
      username: undefined,
      password: undefined
    }
  }

  public addRow() {
    const entity: ICamera = {
      id: undefined,
      port: undefined,
      description: undefined,
      host: undefined,
      url: undefined,
      securityType: undefined,
      username: undefined,
      password: undefined
    }
    this.showForm(entity);
  }

  public showForm(entity: ICamera) {
    const dialogRef = this.dialog.open(CameraFormComponent, {
      width: '600px',
      disableClose: true,
      data: { entity: entity }
    });

    dialogRef.afterClosed().subscribe(camera => {
      if (camera) {
        this.cameraService.save(camera).subscribe(response => {
          this.setFilter();
        });
      }
    });
  }

  delete(entity: ICamera): void {
    const dialogRef = this.confirmationDialogService.showConfirmationDialog('¿Desea eliminar el registro?', '300px', 'Aceptar', 'Cancelar');
    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.cameraService.delete(entity).subscribe(response => {
          const snacBarRef = this.snackBar.open(response.message, 'Deshacer', {
            duration: 3000
          });
          this.setFilter();

          snacBarRef.onAction().subscribe(() => {
            this.cameraService.save(entity).subscribe(response => {
              this.setFilter();
            });
          });
        });

      }
    });
  }
}
