import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RegistrarArticulo } from './registrar-articulo';

describe('RegistrarArticulo', () => {
  let component: RegistrarArticulo;
  let fixture: ComponentFixture<RegistrarArticulo>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RegistrarArticulo]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RegistrarArticulo);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
