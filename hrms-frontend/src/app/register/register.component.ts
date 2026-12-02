import { Component, OnInit, inject, signal, afterNextRender } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../services/auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  // 1. HttpClientModule ko clean remove kiya gaya hai terminal warnings hatane ke liye
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './register.component.html',
  styleUrl: './register.component.css'
})
export class RegisterComponent implements OnInit {

  registerPayload = {
    firstName: '',
    lastName: '',
    username: '',
    email: '',
    phone: '',
    designation: '',
    password: '',
    captchaCode: ''
  };

  confirmPassword = '';
  
  // 2. State variables ko reactively update karne ke liye modern signals me badla hai
  captchaImageUrl = signal<string>('');
  errorMessage = signal<string>('');
  successMessage = signal<string>('');

  // 3. Components se raw connectivity hatakar service layer se mapping ki hai
  private authService = inject(AuthService);
  private router = inject(Router);

  constructor() {
    // 💡 SSR Solution: afterNextRender ensure karta hai ki code sirf browser par execute ho
    afterNextRender(() => {
      this.refreshCaptcha();
    });
  }

  ngOnInit(): void {
    // Framework lifecycles safely optimized inside constructor pipeline
  }

  refreshCaptcha(): void {
    // 4. AuthService ka central endpoint call use kiya hai data binding ke liye
    this.authService.getCaptcha().subscribe({
      next: (response: { image: string }) => {
        if (response && response.image) {
          this.captchaImageUrl.set(response.image);
        }
      },
      error: (err) => {
        this.errorMessage.set('Failed to load security verification challenge image.');
        console.error('Captcha error trace:', err);
      }
    });
  }

  onRegisterSubmit(): void {
    this.errorMessage.set('');
    this.successMessage.set('');

    if (this.registerPayload.password !== this.confirmPassword) {
      this.errorMessage.set('Passwords do not match. Please verify.');
      return;
    }

    // 5. Registration connection bypass execution route link to backend mapping service
    this.authService.register(this.registerPayload).subscribe({
      next: (response: any) => {
        this.successMessage.set('Registration successful! Redirecting to login portal...');
        
        // Reset code object state buffers
        this.registerPayload = { 
          firstName: '', lastName: '', username: '', email: '', 
          phone: '', designation: '', password: '', captchaCode: '' 
        };
        this.confirmPassword = '';

        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 2000);
      },
      error: (err: any) => {
        const errorMsg = err && err.error && typeof err.error === 'string' 
          ? err.error 
          : 'Registration processing failed.';
        this.errorMessage.set(errorMsg);
        
        this.refreshCaptcha();
        this.registerPayload.captchaCode = '';
      }
    });
  }
}
