import { Component, forwardRef, OnInit } from '@angular/core';
import { NG_VALUE_ACCESSOR } from '@angular/forms';
import { IImageTicket } from 'src/app/interfaces/image-ticket';

@Component({
  selector: 'images-from-camera-validator',
  templateUrl: './images-from-camera-validator.component.html',
  styleUrls: ['./images-from-camera-validator.component.scss'],
  providers: [
    {
      provide: NG_VALUE_ACCESSOR,
      multi: true,
      useExisting: forwardRef(() => ImagesFromCameraValidatorComponent),
    }
  ]
})
export class ImagesFromCameraValidatorComponent implements OnInit {

  images: Array<IImageTicket>;

  constructor() { }

  ngOnInit(): void {
  }

  get onValueChange(): Array<IImageTicket> {
    return this.images;
  }

  writeValue(images: Array<IImageTicket>): void {
    this.images = images;
  }

  registerOnChange(fn: any): void {
    this.onChange = fn;
  }
  registerOnTouched(fn: any): void {
    this.onTouch = fn;
  }
  onChange = (images: Array<IImageTicket>) => { };

  onTouch = (images: Array<IImageTicket>) => { };

}
