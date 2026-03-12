import{Component,  inject} from '@angular/core';
import { RouterLink} from '@angular/router';
import {Button} from 'primeng/button';
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {UserStore} from './user-store.service'
import {InputText} from 'primeng/inputtext';
import {Password} from 'primeng/password';
import {RegisterRequest} from '../../api';
import {CommonModule} from '@angular/common';

@Component({
    selector: 'app-register',
    standalone: true,
    imports: [ReactiveFormsModule, Button, InputText, Password, RouterLink, CommonModule],
    templateUrl:  './register.html',
    styleUrl: './register.css',
})
export class Register {
  private userStore = inject(UserStore);

  registerForm = new FormGroup({
    username: new FormControl('', { nonNullable: true, validators: [Validators.required] }),
    email: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.email] }),
    password: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.minLength(6)] }),
  });


  onRegister() {
    if (this.registerForm.valid) {
      const userData = this.registerForm.getRawValue() as RegisterRequest;
      this.userStore.registerUser(userData);
    }
  }
}
