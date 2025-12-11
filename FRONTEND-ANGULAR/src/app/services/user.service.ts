import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { HttpHeaders } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class UserService {
  private apiUrl = 'http://localhost:8080/api/perfil'; // endpoint del backend

  constructor(private http: HttpClient) {}

  // Obtiene datos de un usuario por ID
  getPerfil(id: number): Observable<any> {
    const token = localStorage.getItem('token'); // JWT guardado al login
    const headers = token
      ? new HttpHeaders().set('Authorization', `Bearer ${token}`)
      : undefined;

    return this.http.get(`${this.apiUrl}/${id}`, { headers });
  }
}
