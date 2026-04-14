import {Routes} from '@angular/router';
import {Register} from './features/register/register';
import {Login} from './features/login/login';
import {Discovery} from './features/discovery/discovery';
import {Tasks} from './features/tasks/tasks';

import { authGuard } from './features/auth/auth.guard';

export const routes: Routes = [
  {
    path: '',
    component: Login
  },
  {
    path: 'register',
    component: Register
  },
  {
    path: 'login',
    component: Login
  },
  {
    path: 'tasks',
    canActivate: [authGuard],
    component: Tasks,
  },
  {
    path: 'discovery',
    component: Discovery
  },

];
