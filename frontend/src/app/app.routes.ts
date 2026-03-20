import {Routes} from '@angular/router';
import {Home} from './features/home/home';
import {Register} from './features/register/register';
import {Login} from './features/login/login';
import {Discovery} from './features/discovery/discovery';
import {Tasks} from './features/tasks/tasks';

export const routes: Routes = [
  {
    path: '',
    component: Home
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
    component: Tasks,
  },
  {
    path: 'discovery',
    component: Discovery
  }
];
