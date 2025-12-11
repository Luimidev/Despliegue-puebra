import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Mozo } from './mozo.component';

describe('Mozo', () => {
  let component: Mozo;
  let fixture: ComponentFixture<Mozo>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Mozo]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Mozo);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
