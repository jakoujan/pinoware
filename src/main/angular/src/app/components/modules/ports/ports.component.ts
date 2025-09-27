import { AfterViewInit, Component, OnDestroy, OnInit } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { MatSnackBar } from '@angular/material/snack-bar';
import { IPortFilter } from 'src/app/filters/filter';
import { IPort } from 'src/app/interfaces/interfaces';
import { NavigationService } from 'src/app/services/navigation.service';
import { PortService } from 'src/app/services/port.service';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../base-component/base-component.component';
import { PortFormComponent } from '../port-form/port-form.component';
@Component({
  selector: 'app-ports',
  templateUrl: './ports.component.html',
  styleUrls: ['./ports.component.scss']
})
export class PortsComponent extends BaseComponent implements AfterViewInit, OnInit, OnDestroy {
  filter: IPortFilter = {
    entity: {
      id: undefined,
      description: undefined,
      hash: undefined,
      type: undefined,
      scaleType: undefined,
      mtType: undefined,
      name: undefined,
      ipAddress: undefined,
      port: undefined,
      baudrate: undefined,
      parity: undefined,
      databits: undefined,
      stopbits: undefined,
      active: undefined
    },
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }

  ports: Array<IPort> = [];
  constructor(
    private portService: PortService,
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
    this.portService.filter(this.filter).subscribe(response => {
      this.ports = response.fields.ports;
    });
  }

  toggleSearchBar() {
    this.filter.hidden = !this.filter.hidden;
    this.filter.entity = {
      id: undefined,
      description: undefined,
      hash: undefined,
      type: undefined,
      scaleType: undefined,
      mtType: undefined,
      name: undefined,
      ipAddress: undefined,
      port: undefined,
      baudrate: undefined,
      parity: undefined,
      databits: undefined,
      stopbits: undefined,
      active: undefined
    }
  }

  public addRow() {
    const entity: IPort = {
      id: undefined,
      description: undefined,
      hash: undefined,
      type: undefined,
      scaleType: undefined,
      mtType: undefined,
      name: undefined,
      ipAddress: undefined,
      port: undefined,
      baudrate: undefined,
      parity: undefined,
      databits: undefined,
      stopbits: undefined,
      active: undefined
    }
    this.showForm(entity);
  }

  public showForm(entity: IPort) {
    const dialogRef = this.dialog.open(PortFormComponent, {
      width: '600px',
      disableClose: true,
      data: { entity: entity }
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.portService.save(result.entity).subscribe(response => {
          this.setFilter();
        });
      }
    });
  }

  delete(entity: IPort): void {
    const dialogRef = this.confirmationDialogService.showConfirmationDialog('¿Desea eliminar el registro?', '300px', 'Aceptar', 'Cancelar');
    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.portService.delete(entity).subscribe(response => {
          const snacBarRef = this.snackBar.open(response.message, 'Deshacer', {
            duration: 3000
          });
          this.setFilter();

          snacBarRef.onAction().subscribe(() => {
            this.portService.save(entity).subscribe(response => {
              this.setFilter();
            });
          });
        });

      }
    });
  }
}
