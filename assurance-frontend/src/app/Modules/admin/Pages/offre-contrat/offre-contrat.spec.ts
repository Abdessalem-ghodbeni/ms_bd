import { ComponentFixture, TestBed } from '@angular/core/testing';

import { OffreContrat } from './offre-contrat';

describe('OffreContrat', () => {
  let component: OffreContrat;
  let fixture: ComponentFixture<OffreContrat>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [OffreContrat]
    })
    .compileComponents();

    fixture = TestBed.createComponent(OffreContrat);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
