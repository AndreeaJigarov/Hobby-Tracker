import {inject, Injectable, signal} from '@angular/core';


import {AuthControllerService, RegisterRequest, RegisterResponse} from '../../api';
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

  constructor(){}

}

