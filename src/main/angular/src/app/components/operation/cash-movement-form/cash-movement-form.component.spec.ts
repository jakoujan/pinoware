import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CashMovementFormComponent } from './cash-movement-form.component';

describe('CashMovementFormComponent', () => {
  let component: CashMovementFormComponent;
  let fixture: ComponentFixture<CashMovementFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ CashMovementFormComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CashMovementFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
