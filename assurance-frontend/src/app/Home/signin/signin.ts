import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../Core/Services/Authentification/auth-service';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { CommonModule } from '@angular/common';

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

    const payload = {
      email: this.loginForm.value.email,
      password: this.loginForm.value.password,
      isActive: true,
    };
    console.log('payload', payload);
    this.authService.login(payload as any).subscribe({
      next: (response) => {
        this.loading = false;

        Swal.fire({
          position: 'top-end',
          icon: 'success',
          title: 'Connexion réussie',
          showConfirmButton: false,
          timer: 1500,
        });

        // this.router.navigate(['/admin']);
      },

      error: (error) => {
        this.loading = false;

        Swal.fire({
          icon: 'error',
          title: 'Erreur',
          text: error?.error?.message || error?.error || 'Email ou mot de passe incorrect',
        });
      },
    });
  }
}
