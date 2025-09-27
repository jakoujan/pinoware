import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TruckScaleTicketComponent } from './truck-scale-ticket.component';

describe('TruckScaleTicketComponent', () => {
  let component: TruckScaleTicketComponent;
  let fixture: ComponentFixture<TruckScaleTicketComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ TruckScaleTicketComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(TruckScaleTicketComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
