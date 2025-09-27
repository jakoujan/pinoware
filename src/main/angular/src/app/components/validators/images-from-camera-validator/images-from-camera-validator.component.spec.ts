import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ImagesFromCameraValidatorComponent } from './images-from-camera-validator.component';

describe('ImagesFromCameraValidatorComponent', () => {
  let component: ImagesFromCameraValidatorComponent;
  let fixture: ComponentFixture<ImagesFromCameraValidatorComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ImagesFromCameraValidatorComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(ImagesFromCameraValidatorComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
