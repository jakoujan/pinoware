import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PaymentsValidatorComponent } from './payments-validator.component';

describe('PaymentsValidatorComponent', () => {
  let component: PaymentsValidatorComponent;
  let fixture: ComponentFixture<PaymentsValidatorComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ PaymentsValidatorComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(PaymentsValidatorComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
