import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private apiUrl = 'http://localhost:8080/api/auth'; 

  private loggedIn: BehaviorSubject<boolean>;

  // Observable para que otros componentes sepan si hay sesión iniciada
  loggedIn$: Observable<boolean>;

  constructor(private http: HttpClient) {
    // Inicializar el BehaviorSubject solo si estamos en navegador
    const token = (typeof window !== 'undefined') ? localStorage.getItem('token') : null;
    this.loggedIn = new BehaviorSubject<boolean>(!!token);
    this.loggedIn$ = this.loggedIn.asObservable();
  }

  // Registro de usuario
  register(user: { nombre: string, apellido: string, email: string, password: string, confirmPassword: string }): Observable<any> {
    return this.http.post(`${this.apiUrl}/register`, user);
  }

  // Login de usuario
  login(credentials: { email: string, password: string }): Observable<any> {
    return new Observable(observer => {
      this.http.post(`${this.apiUrl}/login`, credentials).subscribe({
        next: (res: any) => {
          if (typeof window !== 'undefined' && res.token) {
            localStorage.setItem('token', res.token);
            localStorage.setItem('role', res.role);
            localStorage.setItem('idUsuario', res.idUsuario);
            localStorage.setItem('email', res.email || '');

            if (res.idUsuario) {
              localStorage.setItem('idUsuario', res.idUsuario.toString());
            }
          }
          this.loggedIn.next(true);
          observer.next(res);
          observer.complete();
        },
        error: (err) => {
          observer.error(err);
        }
      });
    });
  }

  // Logout
  logout(): void {
    if (typeof window !== 'undefined') {
      localStorage.removeItem('token');
      localStorage.removeItem('role');
      localStorage.removeItem('email');
    }
    this.loggedIn.next(false);
  }

  // Obtener token
  getToken(): string | null {
    if (typeof window !== 'undefined') {
      return localStorage.getItem('token');
    }
    return null;
  }

  // Obtener rol
  getRole(): string | null {
    if (typeof window !== 'undefined') {
      return localStorage.getItem('role');
    }
    return null;
  }
  // Obtener ID de usuario
  getUserId(): number | null {
  if (typeof window !== 'undefined') {
    const id = localStorage.getItem('idUsuario') ?? localStorage.getItem('id');
    return id ? Number(id) : null;
  }
  return null;
}

  // Obtener info del usuario
  getUser(): any {
    if (typeof window !== 'undefined') {
      const email = localStorage.getItem('email');
      const role = localStorage.getItem('role');
      if (email && role) {
        return { email, role };
      }
    }
    return null;
  }

  // Verificar si el usuario está logueado
  isLoggedIn(): boolean {
    return typeof window !== 'undefined' && !!this.getToken();
  }
}

