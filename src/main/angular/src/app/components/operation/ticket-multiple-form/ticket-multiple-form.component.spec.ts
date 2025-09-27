import { ComponentFixture, TestBed, waitForAsync } from '@angular/core/testing';

import { TicketMultipleFormComponent } from './ticket-multiple-form.component';

describe('TicketMultipleFormComponent', () => {
  let component: TicketMultipleFormComponent;
  let fixture: ComponentFixture<TicketMultipleFormComponent>;

  beforeEach(waitForAsync(() => {
    TestBed.configureTestingModule({
      declarations: [ TicketMultipleFormComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(TicketMultipleFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
