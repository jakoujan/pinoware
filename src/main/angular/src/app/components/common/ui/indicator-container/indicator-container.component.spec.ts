import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IndicatorContainerComponent } from './indicator-container.component';

describe('IndicatorContainerComponent', () => {
  let component: IndicatorContainerComponent;
  let fixture: ComponentFixture<IndicatorContainerComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ IndicatorContainerComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(IndicatorContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
