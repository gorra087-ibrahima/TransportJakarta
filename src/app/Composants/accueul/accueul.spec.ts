import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Accueul } from './accueul';

describe('Accueul', () => {
  let component: Accueul;
  let fixture: ComponentFixture<Accueul>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Accueul],
    }).compileComponents();

    fixture = TestBed.createComponent(Accueul);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
