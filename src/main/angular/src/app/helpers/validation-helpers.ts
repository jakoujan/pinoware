import { AbstractControl, ValidationErrors, AsyncValidatorFn, ValidatorFn } from '@angular/forms';
import { Observable, timer } from 'rxjs';
import { UserService } from '../services/user.service';
import { map, switchMap } from 'rxjs/operators';
import { IResponse } from '../interfaces/response';
import { IImageTicket } from '../interfaces/image-ticket';
import { ITicketPayment } from '../interfaces/ticket-payment';

export interface BooleanFn {
  (): boolean;
}

export function validateName(userService: UserService): AsyncValidatorFn {
  return (control: AbstractControl): Observable<ValidationErrors | null> => {
    return timer(1000).pipe(switchMap(() => userService.isNameExists(control.value)),
      map((response) => {
        let r = response as unknown as IResponse;
        return r.fields.exists ? { usernameExists: true } : null;
      }));
  }
}

export function validIp(control: AbstractControl): ValidationErrors | null {
  const value: string = control.value || '';
  if (value) {
    const valid = value.match('^(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$');
    return valid ? null : { validIp: true };
  } else {
    return null;
  }
}

export function onlyNumber(control: AbstractControl): ValidationErrors | null {
  if (!control.value) return null;
  if (isNaN(control.value)) {
    return { onlyNumber: true };
  }

  return null;
}

export function portTypeValidator(predicate: BooleanFn, validator: ValidatorFn): ValidatorFn {
  return (formControl => {
    let error = null;
    if (predicate()) {
      error = validator(formControl);
    }
    console.log(predicate(), error);
    return error;
  });
}

export function conditionalValidator(predicate: BooleanFn, validator: ValidatorFn, errorNamespace?: string): ValidatorFn {
  return (formControl => {
    if (!formControl.parent) {
      return null;
    }
    let error = null;
    if (predicate()) {
      error = validator(formControl);
    }
    if (errorNamespace && error) {
      const customError = {};
      customError[errorNamespace] = error;
      error = customError
    }
    return error;
  });
}

export interface BooleanFn {
  (): boolean;
}

export function imagesFromCameras(quantity: number): ValidatorFn {
  return ((control: AbstractControl): ValidationErrors | null => {
    const errors: ValidationErrors = {};
    const images = control.value as Array<IImageTicket>;

    if (images && images.length === 0) {
      errors.noImagesFromCamera = {
        message: 'No se ha obtenido imágenes del circuito de cámaras'
      };
    } else if (images.length !== quantity) {
      errors.invalidImagesNumber = {
        message: 'No se completaron correctamente el numero de imágenes de cámara'
      };
    }
    return Object.keys(errors).length ? errors : null;
  });
}

export function totalToPayValidator(totalToPay: number): ValidatorFn {
  return ((formControl: AbstractControl): ValidationErrors | null => {
    const payments: Array<ITicketPayment> = formControl.value;

    if (payments.length === 0) {
      return {
        noPayments: true
      };
    }

    let total: number = 0.00;
    payments.forEach(p => {
      total += +p.amount;
    });
    console.log(totalToPay, total);
    if (totalToPay !== total) {
      return {
        notEqualToTotalToPay: true
      };
    }

    return null;
  });
}
