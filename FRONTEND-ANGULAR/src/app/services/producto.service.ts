import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, BehaviorSubject } from 'rxjs';


export interface Producto {
  id?: number;
  categoria: 'Menu' | 'Plato_a_la_Carta' | 'Bebida';
  nombre?: string;       
  descripcion?: string;  
  precio: number;
  cantidad: number;
  entrada?: string;       
  platoFondo?: string;  
  imgURL?: string; 
}

@Injectable({
  providedIn: 'root'
})
export class ProductosService {
  private apiUrl = 'http://localhost:8080/api/productos';

  private productosSubject = new BehaviorSubject<Producto[]>([]);
  productos$ = this.productosSubject.asObservable();

  constructor(private http: HttpClient) {}

  obtenerProductos(): Observable<Producto[]> {
    return this.http.get<Producto[]>(this.apiUrl);
  }

  cargarProductos(): void {
    this.http.get<Producto[]>(this.apiUrl).subscribe({
      next: (data) => this.productosSubject.next(data),
      error: (err) => {
        console.error('Error cargando productos', err);
        this.productosSubject.next([]);
      }
    });
  }

  crearProducto(producto: Producto): Observable<Producto> {
    return this.http.post<Producto>(this.apiUrl, producto);
  }

  actualizarProducto(id: number, producto: Producto): Observable<Producto> {
    return this.http.put<Producto>(`${this.apiUrl}/${id}`, producto);
  }

  eliminarProducto(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
