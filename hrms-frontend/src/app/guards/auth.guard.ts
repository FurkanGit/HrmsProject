import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

export const authGuard: CanActivateFn = (route, state) => {
  const authService = inject(AuthService);
  const router = inject(Router);

  if (authService.isLoggedIn()) {
    return true; // Grant page access
  } else {
    // Redirect unauthenticated requests back to login page
    router.navigate(['/login'], { queryParams: { returnUrl: state.url } });
    return false; // Restrict access
  }
};
