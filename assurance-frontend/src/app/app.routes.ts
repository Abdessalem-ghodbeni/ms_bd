import { Routes } from '@angular/router';
import { Home } from './Home/home/home';
import { Signup } from './Home/signup/signup';
import { Signin } from './Home/signin/signin';

export const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: Home },
  { path: 'signup', component: Signup },
  { path: 'signin', component: Signin },
  {
    path: 'admin',
    loadChildren: () => import('./Modules/admin/admin-module').then((m) => m.AdminModule),
    // canActivate: [authGuard],
    data: { roles: ['ADMIN'] },
  },
];
