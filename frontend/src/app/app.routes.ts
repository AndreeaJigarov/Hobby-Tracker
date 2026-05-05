import {Routes} from '@angular/router';
import {Register} from './features/register/register';
import {Login} from './features/login/login';
import {Discovery} from './features/discovery/discovery';
import {Tasks} from './features/tasks/tasks';
import {Connections} from './features/connections/connections';

import { authGuard } from './features/auth/auth.guard';
import { Heatmap } from './features/heatmap/heatmap';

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
  {
    path: 'heatmap',
    component: Heatmap
  }
    path: 'connections',
    canActivate: [authGuard],
    component: Connections,
  },

];
