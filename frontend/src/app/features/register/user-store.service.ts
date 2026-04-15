import {inject, Injectable, signal} from '@angular/core';


import {AuthControllerService, LoginRequest, LoginResponse, RegisterRequest, RegisterResponse} from '../../api';
import {Router} from '@angular/router';
import { JwtHelperService } from '@auth0/angular-jwt';


@Injectable({providedIn: 'root'})
export class UserStore{
  private authController =inject(AuthControllerService);
  private router = inject(Router);

  private jwtHelper = inject(JwtHelperService);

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

  logout(): void {
    localStorage.removeItem('token');
    this.router.navigate(['/login']);
}
  //verifica daca userul e logat si token-ul e valid
  isLoggedIn(): boolean {
    const token = localStorage.getItem('token');

    // 1. Daca token-ul nu exista (e null sau gol)
    if (!token) {
      return false;
    }

    try {
      // 2. Verificam daca token-ul este valid ai nu a expirat
      return !this.jwtHelper.isTokenExpired(token);
    } catch (e) {
      // 3. Daca token-ul este corupt/modificat manual, isTokenExpired va da eroare
      return false;
    }

  }

  constructor(){}

}

