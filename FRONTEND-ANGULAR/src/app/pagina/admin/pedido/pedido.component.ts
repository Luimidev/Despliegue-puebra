import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { HttpClient } from '@angular/common/http';


export interface DetallePedido {
  idProducto: number;
  nombreProducto: string;
  cantidad: number;
  subtotal: number;
}

export interface Boleta {
  numeroBoleta: string;
  fecha: string;
  medioPago: string;
  nombreUsuario: string;
  apellidoUsuario: string;
  total: number;
  qrData: string;
  detalles: DetallePedido[];
}

export interface PedidoCompletoDTO {
  idPedido: number;
  fecha: string;
  total: number;
  estado: string;
  detalles: DetallePedido[];
  boleta: Boleta;
}

@Component({
  selector: 'app-pedido',
  standalone: true,
  imports: [FormsModule, CommonModule, RouterModule],
  templateUrl: './pedido.component.html',
  styleUrl: './pedido.component.css'
})
export class PedidoComponent implements OnInit {

  pedidos: PedidoCompletoDTO[] = [];
  rol: string = 'ADMIN';

  // Inyectamos HttpClient directamente
  constructor(private http: HttpClient) { }

  ngOnInit(): void {
    this.cargarPedidos();
  }

  cargarPedidos() {
    const url = `http://localhost:8080/api/pedidos?rol=${this.rol}`;
    this.http.get<PedidoCompletoDTO[]>(url).subscribe(
      data => {
        this.pedidos = data;
      },
      error => {
        console.error('Error al cargar pedidos:', error);
      }
    );
  }

  cambiarEstado(pedidoId: number, nuevoEstado: string) {
    const url = `http://localhost:8080/api/pedidos/${pedidoId}/estado?rol=${this.rol}`;
    this.http.put<PedidoCompletoDTO>(url, nuevoEstado).subscribe(
      updated => {
        console.log('Estado actualizado:', updated);
        this.cargarPedidos(); // refresca la lista
      },
      error => {
        console.error('Error al actualizar estado:', error);
      }
    );
  }
}

