import { Component, inject } from '@angular/core';
import { FormBuilder, Validators, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { InputTextModule } from 'primeng/inputtext';
import { PasswordModule } from 'primeng/password';
import { ButtonModule } from 'primeng/button';
import { RouterLink } from '@angular/router';
import { UserStore } from '../register/user-store.service';
import {LoginRequest} from '../../api';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, InputTextModule, PasswordModule, ButtonModule, RouterLink],
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})
export class Login {
  private formBuilder = inject(FormBuilder);


  public userStore = inject(UserStore);

  loginForm = this.formBuilder.group({
    username: ['', [Validators.required]],
    password: ['', [Validators.required]]
  });

  onLogin() {
    if (this.loginForm.valid) {
      const userData = this.loginForm.getRawValue() as LoginRequest;

      this.userStore.loginUser(userData);
    } else {
      this.loginForm.markAllAsTouched();
    }
  }

  get isUsernameInvalid() {
    const control = this.loginForm.get('username');
    return control?.invalid && control?.touched;
  }

  get isPasswordInvalid() {
    const control = this.loginForm.get('password');
    return control?.invalid && control?.touched;
  }
}
