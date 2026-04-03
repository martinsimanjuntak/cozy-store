import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map, tap } from 'rxjs';
import { AuthUser } from './auth.model';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly http = inject(HttpClient);
  private readonly storageKey = 'cozy-store-session-user';

  login(username: string, password: string): Observable<AuthUser> {
    return this.http.post<{
      token: string;
      tokenType: string;
      username: string;
      fullName: string;
      role: AuthUser['role'];
    }>('/api/auth/login', { username, password }).pipe(
      map((response) => ({
        token: response.token,
        tokenType: response.tokenType,
        username: response.username,
        name: response.fullName,
        role: response.role
      })),
      tap((user) => this.setCurrentUser(user))
    );
  }

  getCurrentUser(): AuthUser | null {
    const storedValue = localStorage.getItem(this.storageKey);

    if (!storedValue) {
      return null;
    }

    try {
      return JSON.parse(storedValue) as AuthUser;
    } catch {
      return null;
    }
  }

  setCurrentUser(user: AuthUser): void {
    localStorage.setItem(this.storageKey, JSON.stringify(user));
  }

  logout(): void {
    localStorage.removeItem(this.storageKey);
  }

  isLoggedIn(): boolean {
    return !!this.getCurrentUser()?.token;
  }
}
