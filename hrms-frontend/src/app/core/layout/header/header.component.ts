import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router'; 
import { AuthService } from '../../../services/auth.service'; // 💡 Fixed Path Depth

@Component({
  selector: 'app-header',
  standalone: true,
  imports: [CommonModule, RouterModule], 
  templateUrl: './header.component.html',
  styleUrl: './header.component.css'
})
export class HeaderComponent {

  public authService = inject(AuthService); // 💡 Public visibility for template flow control
  private router = inject(Router);

  getAvatarUrl(): string {
    const user = this.authService.getCurrentUser();
    if (user && user.username) {
      return `https://ui-avatars.com{encodeURIComponent(user.username)}&background=random&color=fff&rounded=true`;
    }
    return 'https://ui-avatars.com';
  }

  getUserName(): string {
    const user = this.authService.getCurrentUser();
    return user ? user.username : 'Profile';
  }

  onLogoutClick(): void {
    this.authService.logout().subscribe({
      next: () => {
        this.authService.logoutUser();
        this.router.navigate(['/login']);
      },
      error: (err: any) => { // 💡 Strict type mapping parameter fix
        console.error('Header logout failure trace:', err);
        this.authService.logoutUser();
        this.router.navigate(['/login']);
      }
    });
  }
}
