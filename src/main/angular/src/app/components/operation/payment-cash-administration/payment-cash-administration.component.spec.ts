import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PaymentCashAdministrationComponent } from './payment-cash-administration.component';

describe('PaymentCashAdministrationComponent', () => {
  let component: PaymentCashAdministrationComponent;
  let fixture: ComponentFixture<PaymentCashAdministrationComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ PaymentCashAdministrationComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(PaymentCashAdministrationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
