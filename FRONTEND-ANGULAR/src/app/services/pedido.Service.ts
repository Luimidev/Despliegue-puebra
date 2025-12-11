import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PedidoService {
  private apiUrl = 'http://localhost:8080/api/pedidos/usuario'; // Ajusta tu URL

  constructor(private http: HttpClient) {}

  getPedidos(idUsuario: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/${idUsuario}`);
  }
}

