import {Routes} from '@angular/router';
import {Home} from './features/home/home';
import {Tasks} from './features/tasks/tasks';

export const routes: Routes = [
  {
    path: '',
    component: Home,
  },
  //added tasks path
  {
    path: 'tasks',
    component: Tasks,
  },
];
