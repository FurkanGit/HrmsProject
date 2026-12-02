import { Routes } from '@angular/router';
import { MasterLayoutComponent } from './core/layout/master-layout/master-layout.component';
import { HomeComponent } from './home/home.component';
import { LoginComponent } from './login/login.component';
import { RegisterComponent } from './register/register.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { ProfileComponent } from './profile/profile.component';
import { ChangePasswordComponent } from './change-password/change-password.component';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  {
    path: '',
    component: MasterLayoutComponent, // This component renders Header and Footer globally
    children: [
      { path: '', redirectTo: 'home', pathMatch: 'full' },
      
      // Public Pages (WITH Header/Footer but NO Sidebar)
      { path: 'home', component: HomeComponent },
      { path: 'login', component: LoginComponent },
      { path: 'register', component: RegisterComponent },

      // Protected Pages (WITH Header/Footer AND WITH Sidebar)
      // Middleware guard intercepts unauthenticated attempts before these activate
      { 
        path: 'dashboard', 
        component: DashboardComponent, 
        canActivate: [authGuard] 
      },
      { 
        path: 'profile', 
        component: ProfileComponent, 
        canActivate: [authGuard] 
      },
      { 
        path: 'change-password', 
        component: ChangePasswordComponent, 
        canActivate: [authGuard] 
      }
    ]
  },
  { path: '**', redirectTo: 'home' } // Wildcard matches fall back safely
];
