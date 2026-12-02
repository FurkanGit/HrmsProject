import { Component, OnInit, inject, signal, afterNextRender } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent implements OnInit {
  
  loginPayload = {
    email: '',
    password: '',
    captchaCode: ''
  };
  
  captchaImageUrl = signal<string>('');
  errorMessage = signal<string>('');

  private authService = inject(AuthService);
  private router = inject(Router);

  constructor() {
    // 💡 SSR Fix: Yeh block server par bypass hoga aur sirf client browser par execute hoga
    afterNextRender(() => {
      this.refreshCaptcha();
    });
  }

  ngOnInit(): void {
    // SSR safe framework guidelines ke liye pehla execution constructor me schedule kiya gaya hai
  }

  refreshCaptcha(): void {
    this.authService.getCaptcha().subscribe({
      next: (response: { image: string }) => {
        if (response && response.image) {
          // Check karein agar data URL schema prefix missing hai toh automatically append karein
          const base64Prefix = response.image.startsWith('data:image') 
            ? response.image 
            : `data:image/png;base64,${response.image}`;
          
          this.captchaImageUrl.set(base64Prefix);
        }
      },
      error: () => {
        this.errorMessage.set('Failed to load security verification challenge image.');
      }
    });
  }

  onLoginSubmit(): void {
    this.errorMessage.set('');
    this.authService.login(this.loginPayload).subscribe({
      next: (response: any) => {
        this.authService.loginUser(response);
        this.router.navigate(['/dashboard']);
      },
      error: (err: any) => {
        const errorMsg = err && err.error && typeof err.error === 'string' 
          ? err.error 
          : 'Authentication process failed.';
        this.errorMessage.set(errorMsg);
        this.refreshCaptcha();
        this.loginPayload.captchaCode = '';
      }
    });
  }
}
