import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { SecurityService } from 'src/app/services/security.service';
import { UntypedFormGroup, UntypedFormBuilder, Validators } from '@angular/forms';
import { SessionStorageService } from 'ngx-webstorage';
import { constants } from 'src/environments/environment';
import { KeyboardService } from 'src/app/services/keyboard.service';
import { MatSnackBar } from '@angular/material/snack-bar';
import { IActivation } from "src/app/interfaces/activation";
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { ISession } from 'src/app/interfaces/dto/dto';
import { IUser } from 'src/app/interfaces/interfaces';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent implements OnInit {

  title: string = 'Template';
  loginForm: UntypedFormGroup;
  user: IUser;

  constructor(
    private router: Router,
    private securityService: SecurityService,
    private formBuilder: UntypedFormBuilder,
    private sessionStorage: SessionStorageService,
    private keyboardService: KeyboardService,
    private snackBar: MatSnackBar,
    private dialogService: ConfirmationDialogService) { }

  ngOnInit(): void {
    this.loginForm = this.formBuilder.group({
      user: ['', Validators.required],
      password: ['', Validators.required],
    });
  }

  login() {
    const user: IUser = {
      username: this.loginForm.controls.user.value,
      email: undefined,
      id: undefined,
      modules: undefined,
      active: undefined,
      password: this.loginForm.controls.password.value,
      name: undefined
    }

    this.securityService.login(user, 'Autenticando').subscribe(response => {
      if (response.code === 0) {

        /*const activation: IActivation = response.fields.activation;
        switch (activation.status) {
          case -1:
            this.snackBar.open("Sistema suspendido, favor de llamar a soporte técnico", "Descartar");
            return;
          case 0:
            this.dialogService.showConfirmationDialog("El perido de prueba ha terminado por favor compre la versión completa", "530px").beforeClosed().subscribe(r => {
              if (r) {
                let user: IUser = response.fields.user
                user.modules = [{ "id": "administration", "submodules": [{ "id": "configuration", "access": true, "write": false }] }];
                let session = {
                  user: user,
                  csrf: response.fields.csrf,
                  token: response.fields.token,
                }
                this.sessionStorage.store(constants.SESSION, session);
                this.router.navigate(['modules/configuration']);
                this.keyboardService.change(false);
              }
            });
            break;
          case 10:
            this.snackBar.open("Este es una versión de prueba del sistema, por favor compre la versión completa", "Descartar");
          case 100:
            const session: ISession = {
              user: response.fields.user,
              token: response.fields.token,
            }
            this.sessionStorage.store(constants.SESSION, session);
            this.router.navigate(['modules/dashboard']);
            this.keyboardService.change(false);
        }*/
        const session: ISession = {
          user: response.fields.user,
          token: response.fields.token,
        }
        this.sessionStorage.store(constants.SESSION, session);
        this.router.navigate(['modules/dashboard']);
        this.keyboardService.change(false);

      } else {
        this.snackBar.open(response.message, 'Aceptar', {
          duration: 2000,
        });
      }
    });
  }

  public activateKeyboard() {
    this.keyboardService.setVisible(!this.keyboardService.isVisible());
  }

  public get keyboard() {
    return this.keyboardService.isVisible() ? 'keyboard_hide' : 'keyboard';
  }

  public closeKeyboard() {
    this.keyboardService.change(false);
  }

}
