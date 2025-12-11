import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpHeaders } from '@angular/common/http';

interface PedidoDetalle {
  idProducto: number;
  nombreProducto: string;
  cantidad: number;
  subtotal: number;
}

interface Boleta {
  numeroBoleta: string;
  fecha: string;
  medioPago: string;
  nombreUsuario: string;
  apellidoUsuario?: string;
  total: number;
  detalles: PedidoDetalle[];
}

interface PedidoCompletoDTO {
  idPedido: number;
  fecha: string;
  total: number;
  detalles: PedidoDetalle[];
  boleta: Boleta;
  estado: 'PAGADO' | 'EN_PREPARACION' | 'POR_RECOGER' | 'ENTREGADO';
}

@Component({
  selector: 'app-mozo',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './mozo.component.html',
  styleUrls: ['./mozo.component.css']
})
export class MozoComponent implements OnInit {
  pedidos: PedidoCompletoDTO[] = [];
  fechaSeleccionada: string = '';
  private apiUrl = 'http://localhost:8080/api/pedidos';

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.cargarPedidos();
  }

  cargarPedidos() {
    const token = localStorage.getItem('token') || '';
    const headers = new HttpHeaders({ 'Authorization': `Bearer ${token}` });

    this.http.get<PedidoCompletoDTO[]>(`${this.apiUrl}?rol=MOZO`, { headers })
      .subscribe({
        next: data => this.pedidos = data,
        error: err => console.error('Error al cargar pedidos:', err)
      });
  }

  filtrarPorFecha() {
    if (!this.fechaSeleccionada) {
      this.cargarPedidos();
      return;
    }
    this.pedidos = this.pedidos.filter(p => p.fecha === this.fechaSeleccionada);
  }

  // Cambiar al siguiente estado automáticamente
cambiarEstadoPedido(pedido: PedidoCompletoDTO) {
  let nuevoEstado: PedidoCompletoDTO['estado'] | null = null;

  switch (pedido.estado) {
    case 'PAGADO':
      nuevoEstado = 'EN_PREPARACION';
      break;
    case 'EN_PREPARACION':
      nuevoEstado = 'POR_RECOGER';
      break;
    case 'POR_RECOGER':
      nuevoEstado = 'ENTREGADO';
      break;
    case 'ENTREGADO':
      alert('El pedido ya fue entregado');
      return;
  }

  if (!nuevoEstado) return;

  const token = localStorage.getItem('token') || '';
  const headers = new HttpHeaders({
    'Authorization': `Bearer ${token}`,
    'Content-Type': 'application/json'
  });

  // Enviar al backend como objeto { estado: nuevoEstado }, sin el parámetro rol
  this.http.put(`${this.apiUrl}/${pedido.idPedido}/estado`, { estado: nuevoEstado }, { headers })
    .subscribe({
      next: () => this.cargarPedidos(),
      error: err => console.error('Error al actualizar estado:', err)
    });
}


}
