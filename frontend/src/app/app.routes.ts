import {Routes} from '@angular/router';
import {Home} from './features/home/home';
import {Register} from './features/register/register';
import {Discovery} from './features/discovery/discovery';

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
  },
  {
    path: 'discovery',
    component: Discovery
  }
];
