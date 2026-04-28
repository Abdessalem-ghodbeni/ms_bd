import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../Core/Services/Authentification/auth-service';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';
import { LoginRequest } from '../../Core/Models/LoginRequest';
import { Role } from '../../Core/Models/Role/Role.enum';

@Component({
  selector: 'app-signin',
  imports: [ReactiveFormsModule, CommonModule],
  templateUrl: './signin.html',
  styleUrl: './signin.scss',
})
export class Signin {
  loginForm!: FormGroup;
  loading = false;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router,
  ) {}

  ngOnInit(): void {
    this.loginForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(3)]],
    });
  }

  get f() {
    return this.loginForm.controls;
  }

  onSubmit(): void {
    if (this.loginForm.invalid) {
      this.loginForm.markAllAsTouched();
      return;
    }

    this.loading = true;

    const payload: LoginRequest = {
      email: this.loginForm.value.email,
      password: this.loginForm.value.password,
    };
    console.log('payload', payload);
    this.authService.login(payload).subscribe({
      next: (response: any) => {
        if (response && response.userDetails && response.userDetails.enabled) {
          if (!response.userDetails.active && response == 'ACCOUNT EST NON ACTIVE') {
            Swal.fire({
              icon: 'warning',
              title: 'Account Disabled',
              text: 'Your account is currently disabled. Please contact support.',
            });
            return;
          }
          // Toast success
          const Toast = Swal.mixin({
            toast: true,
            position: 'top-end',
            showConfirmButton: false,
            timer: 1500,
            timerProgressBar: true,
            didOpen: (toast) => {
              toast.addEventListener('mouseenter', Swal.stopTimer);
              toast.addEventListener('mouseleave', Swal.resumeTimer);
            },
          });

          Toast.fire({
            icon: 'success',
            title: `Welcome back, ${response.userDetails.username || 'User'}!`,
          });

          // Stocker les informations utilisateur et les tokens dans le localStorage
          localStorage.setItem('userconnect', JSON.stringify(response.userDetails));
          localStorage.setItem('id_User', response.id);
          localStorage.setItem('accessToken', response.accessToken);

          localStorage.setItem('refreshToken', response.refreshToken);
          localStorage.setItem('state', '0');

          // Redirection basée sur le rôle de l'utilisateur
          const userRole = response.userDetails.role;
          if (userRole === Role.ADMIN) {
            this.router.navigateByUrl('/admin/list-user');
          } else if (userRole === Role.AGENT) {
            this.router.navigateByUrl('/agent/agent-profile');
          } else {
            this.router.navigateByUrl('/client/client-profile');
          }
        } else {
          Swal.fire({
            icon: 'warning',
            title: 'Account Disabled',
            text: 'Your account is currently disabled. Please contact support.',
          });
        }
      },
      error: (err: any) => {
        Swal.fire({
          icon: 'error',
          title: 'Login Failed',
          text: err.error.message || 'An error occurred. Please try again.',
        });
      },
    });
  }
}
