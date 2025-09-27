import { ComponentFixture, TestBed, waitForAsync } from '@angular/core/testing';

import { HaulersComponent } from './haulers.component';

describe('HaulersComponent', () => {
  let component: HaulersComponent;
  let fixture: ComponentFixture<HaulersComponent>;

  beforeEach(waitForAsync(() => {
    TestBed.configureTestingModule({
      declarations: [ HaulersComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(HaulersComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
