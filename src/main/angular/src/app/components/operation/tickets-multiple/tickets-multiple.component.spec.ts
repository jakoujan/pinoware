import { ComponentFixture, TestBed, waitForAsync } from '@angular/core/testing';

import { TicketsMultipleComponent } from './tickets-multiple.component';

describe('TicketsMultipleComponent', () => {
  let component: TicketsMultipleComponent;
  let fixture: ComponentFixture<TicketsMultipleComponent>;

  beforeEach(waitForAsync(() => {
    TestBed.configureTestingModule({
      declarations: [ TicketsMultipleComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(TicketsMultipleComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
