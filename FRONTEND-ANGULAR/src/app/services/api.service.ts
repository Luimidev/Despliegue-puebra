
import { inject, Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';

// En desarrollo usamos proxy '/api' (ver proxy.conf.json). Deja cadena vacía.
// En producción puedes cambiar a la URL absoluta del backend.
// En desarrollo, usar '/api' y configurar proxy.conf.json para evitar CORS.
// En producción, cambia a la URL absoluta (p. ej., 'https://tu-backend.com').
const DEFAULT_API_BASE = '/api';

export interface LoginRequest {
  correo: string;
  contrasena: string;
}

export interface LoginResponse {
  token?: string;
  message?: string;
}

export interface RegistroRequest {
  dni: string;
  nombre: string;
  apellido: string;
  correo: string;
  password: string;
}

@Injectable({ providedIn: 'root' })
export class ApiService {
  private http = inject(HttpClient);
  // Puedes mover esto a un environment o token de inyección más adelante
  private baseUrl = DEFAULT_API_BASE;

  // 🔐 Iniciar sesión
  login(body: LoginRequest): Observable<LoginResponse> {
    return this.http
      .post<LoginResponse>(`${this.baseUrl}/usuarios/login`, body)
      .pipe(catchError(this.handleError));
  }
  // Consulta real a RENIEC vía backend
  buscarDatosReniec(dni: string): Observable<any> {
    return this.http.get(`${this.baseUrl}/usuarios/reniec/${dni}`);
  }


  // 🧍 Registrar nuevo usuario (mantener alias registrar() para compatibilidad)
  registrarUsuario(body: any): Observable<any> {
    return this.http
      .post(`${this.baseUrl}/usuarios/registro`, body)
      .pipe(catchError(this.handleError));
  }
  // 🧾 Guardar boleta
  guardarBoleta(boleta: any): Observable<any> {
    return this.http
      .post(`${this.baseUrl}/boleta/guardar`, boleta)
      .pipe(catchError(this.handleError));
  }

  // Alias para compatibilidad con componentes existentes
  registrar(body: RegistroRequest): Observable<any> {
    return this.registrarUsuario(body);
  }

  // 🔍 Buscar datos del cliente por DNI (usa la API de RENIEC proxyeada por backend)
  buscarPorDni(dni: string): Observable<any> {
    return this.http
      .get(`${this.baseUrl}/reniec/${dni}`)
      .pipe(catchError(this.handleError));
  }

  // 🧾 Generar boleta
  generarBoleta(boleta: any): Observable<any> {
    return this.http
      .post(`${this.baseUrl}/boleta/guardar`, boleta)
      .pipe(catchError(this.handleError));
  }

  // Utilitario de errores
  private handleError(err: HttpErrorResponse) {
    let msg = 'Error de conexión con el servidor';
    if (err.error && typeof err.error === 'object') {
      msg = err.error.message || msg;
    } else if (typeof err.error === 'string') {
      msg = err.error;
    }
    return throwError(() => new Error(msg));
  }
}
