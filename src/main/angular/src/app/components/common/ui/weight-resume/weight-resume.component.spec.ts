import { ComponentFixture, TestBed, waitForAsync } from '@angular/core/testing';

import { WeightResumeComponent } from './weight-resume.component';

describe('WeightResumeComponent', () => {
  let component: WeightResumeComponent;
  let fixture: ComponentFixture<WeightResumeComponent>;

  beforeEach(waitForAsync(() => {
    TestBed.configureTestingModule({
      declarations: [ WeightResumeComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(WeightResumeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
