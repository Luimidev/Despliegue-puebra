import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CompraService {

  private API_URL = 'http://localhost:8080/api/compra';

  constructor(private http: HttpClient) {}

comprar(idUsuario: number, detalles: any[], medioPago: string): Observable<any> {
  const token = localStorage.getItem('token');

  const headers = new HttpHeaders({
    'Content-Type': 'application/json',
    'Authorization': `Bearer ${token}`
  });

  const body = {
    idUsuario,
    detalles,
    medioPago
  };

  return this.http.post(`${this.API_URL}/${idUsuario}`, body, { headers });
}

}