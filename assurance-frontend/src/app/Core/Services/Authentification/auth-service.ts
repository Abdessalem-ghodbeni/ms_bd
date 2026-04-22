import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../../../../Environements/environement';
import { LoginRequest } from '../../Models/LoginRequest';
import { catchError } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  constructor(private http: HttpClient) {}

  login(user: LoginRequest) {
    return this.http.post(`${environment.baseUrl}/auth/login`, user).pipe(
      catchError((error) => {
        console.log('errrr', error);
        throw error;
      }),
    );
  }
}
