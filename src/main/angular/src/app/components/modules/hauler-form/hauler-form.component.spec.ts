import { ComponentFixture, TestBed, waitForAsync } from '@angular/core/testing';

import { HaulerFormComponent } from './hauler-form.component';

describe('HaulerFormComponent', () => {
  let component: HaulerFormComponent;
  let fixture: ComponentFixture<HaulerFormComponent>;

  beforeEach(waitForAsync(() => {
    TestBed.configureTestingModule({
      declarations: [ HaulerFormComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(HaulerFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
