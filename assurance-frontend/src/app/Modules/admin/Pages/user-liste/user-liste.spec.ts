import { ComponentFixture, TestBed } from '@angular/core/testing';

import { UserListe } from './user-liste';

describe('UserListe', () => {
  let component: UserListe;
  let fixture: ComponentFixture<UserListe>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UserListe]
    })
    .compileComponents();

    fixture = TestBed.createComponent(UserListe);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
