import {Routes} from '@angular/router';
import {Home} from './features/home/home';
import {Register} from './features/register/register';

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
    component: class{} // empty page for now
  }
];
