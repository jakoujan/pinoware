import { TestBed } from '@angular/core/testing';

import { CashMovementsService } from './cash-movements.service';

describe('CashMovementsService', () => {
  let service: CashMovementsService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CashMovementsService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
