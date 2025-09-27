import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FloorScaleTicketComponent } from './floor-scale-ticket.component';

describe('FloorScaleTicketComponent', () => {
  let component: FloorScaleTicketComponent;
  let fixture: ComponentFixture<FloorScaleTicketComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ FloorScaleTicketComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(FloorScaleTicketComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
