import { AfterViewInit, Component, OnInit, OnDestroy } from '@angular/core';
import { IForm } from 'src/app/interfaces/form';
import { FormService } from 'src/app/services/form.service';
import { IFormFilter } from "src/app/filters/form-filter";
import { MatDialog } from '@angular/material/dialog';
import { FormFormComponent } from '../form-form/form-form.component';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { BaseComponent } from '../base-component/base-component.component';
import { NavigationService } from 'src/app/services/navigation.service';

@Component({
  selector: 'app-forms',
  templateUrl: './forms.component.html',
  styleUrls: ['./forms.component.scss']
})
export class FormsComponent extends BaseComponent implements AfterViewInit, OnInit, OnDestroy {
  filter: IFormFilter = {
    entity: {
      id: undefined,
      form: undefined,
      uri: undefined,
    },
    pageable: true,
    startDate: undefined,
    endDate: undefined,
    hidden: true,
    page: 0,
    rows: 20
  }

  forms: Array<IForm> = [];
  constructor(
    private formService: FormService,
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
    this.formService.filter(this.filter).subscribe(response => {
      this.forms = response.fields.data;
    });
  }

  toggleSearchBar() {
    this.filter.hidden = !this.filter.hidden;
    this.filter.entity = {
      id: undefined,
      form: undefined,
      uri: undefined,
    }
  }

  public addRow() {
    const entity: IForm = {
      id: undefined,
      form: undefined,
      uri: undefined,
    }
    this.showForm(entity);
  }

  public showForm(entity: IForm) {
    const dialogRef = this.dialog.open(FormFormComponent, {
      width: '600px',
      disableClose: true,
      data: { entity: entity }
    });

    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.formService.save(result.entity).subscribe(response => {
          this.setFilter();
        });
      }
    });
  }

  delete(entity: IForm): void {
    const dialogRef = this.confirmationDialogService.showConfirmationDialog('¿Desea eliminar el registro?', '300px', 'Aceptar', 'Cancelar');
    dialogRef.afterClosed().subscribe(result => {
      if (result) {
        this.formService.delete(entity).subscribe(response => {
          const snacBarRef = this.snackBar.open(response.message, 'Deshacer', {
            duration: 3000
          });
          this.setFilter();

          snacBarRef.onAction().subscribe(() => {
            this.formService.save(entity).subscribe(response => {
              this.setFilter();
            });
          });
        });

      }
    });
  }

}
