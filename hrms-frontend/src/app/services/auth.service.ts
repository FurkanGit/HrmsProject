import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = `${environment.apiUrl}/auth`; 

  constructor(private http: HttpClient) {}

  getCaptcha(): Observable<{ image: string }> {
    const timestamp = new Date().getTime();
    return this.http.get<{ image: string }>(`${this.apiUrl}/captcha?timestamp=${timestamp}`, { withCredentials: true });
  }

  login(payload: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/login`, payload, { withCredentials: true });
  }

  register(payload: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/register`, payload, { withCredentials: true });
  }

  // 💡 Added: Server-side framework context ko logout hit karne ke liye method
  logout(): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/logout`, {}, { withCredentials: true });
  }

  // User storage logic sync handlers
  loginUser(userData: any): void {
    localStorage.setItem('currentUser', JSON.stringify(userData));
  }

  isLoggedIn(): boolean {
    return !!localStorage.getItem('currentUser');
  }

  // 💡 Local storage session parameters cleanup sequence
  logoutUser(): void {
    localStorage.removeItem('currentUser');
  }

  getCurrentUser(): any {
    const user = localStorage.getItem('currentUser');
    return user ? JSON.parse(user) : null;
  }
}
