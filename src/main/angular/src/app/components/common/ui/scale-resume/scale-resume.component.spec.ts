import { ComponentFixture, TestBed, waitForAsync } from '@angular/core/testing';

import { ScaleResumeComponent } from './scale-resume.component';

describe('ScaleResumeComponent', () => {
  let component: ScaleResumeComponent;
  let fixture: ComponentFixture<ScaleResumeComponent>;

  beforeEach(waitForAsync(() => {
    TestBed.configureTestingModule({
      declarations: [ ScaleResumeComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ScaleResumeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
