import { TestBed } from '@angular/core/testing';

import { Protocol } from './protocol';

describe('Protocol', () => {
  let service: Protocol;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Protocol);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
