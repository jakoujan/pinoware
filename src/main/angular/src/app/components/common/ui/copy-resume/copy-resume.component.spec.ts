import { ComponentFixture, TestBed, waitForAsync } from '@angular/core/testing';

import { CopyResumeComponent } from './copy-resume.component';

describe('CopyResumeComponent', () => {
  let component: CopyResumeComponent;
  let fixture: ComponentFixture<CopyResumeComponent>;

  beforeEach(waitForAsync(() => {
    TestBed.configureTestingModule({
      declarations: [ CopyResumeComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CopyResumeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
