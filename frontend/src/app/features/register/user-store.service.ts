import {inject, Injectable, signal} from '@angular/core';


import {AuthControllerService, LoginRequest, LoginResponse, RegisterRequest, RegisterResponse} from '../../api';
import {Router} from '@angular/router';


@Injectable({providedIn: 'root'})
export class UserStore{
  private authController =inject(AuthControllerService);
  private router = inject(Router);

  isLoading = signal(false);


  registerUser(userData: RegisterRequest): void {
    this.isLoading.set(true);

    this.authController.register(userData).subscribe({
      next: (response: RegisterResponse) => {
        console.log('User registered successfully:', response);
        this.isLoading.set(false);
        this.router.navigate(['/login']);
      },
      error: (err) => {
        console.error('Registration failed', err);
        this.isLoading.set(false);
      }
    });
  }

  loginUser(userData: LoginRequest): void {
    this.isLoading.set(true);
    this.authController.login(userData).subscribe({
      next: (response: LoginResponse) => {
        if (response.token) {
          localStorage.setItem('token', response.token);
        }
        this.isLoading.set(false);
        this.router.navigate(['/discovery']);
      },
      error: (err) => {
        this.isLoading.set(false);
        console.error('Login failed', err);
      }
    });
  }

  constructor(){}

}

