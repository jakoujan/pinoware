import { TestBed } from '@angular/core/testing';

import { HaulerService } from './hauler.service';

describe('HaulerService', () => {
  let service: HaulerService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(HaulerService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
