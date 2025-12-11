import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms'; // Necesario para ngModel
import { ProductosService, Producto } from '../../services/producto.service';
import { CompraService } from '../../services/compra.service';
import { NgIf, NgFor } from '@angular/common';


import Swal from 'sweetalert2';

@Component({
  selector: 'app-menu',
  standalone: true,
  imports: [CommonModule, FormsModule, NgIf, NgFor],
  templateUrl: './menu.component.html',
  styleUrls: ['./menu.component.css']
})
export class MenuComponent implements OnInit {

   carritoCollapsed: boolean = true;

  productos: Producto[] = [];
  carrito: any[] = [];
  total = 0;
  medioPago: 'Efectivo' | 'Tarjeta' | 'Yape' | 'Plin' | '' = '';

  qrData?: string;
  loading = true;

   menu: Producto[] = [];
  platosCarta: Producto[] = [];
  bebidas: Producto[] = [];


  constructor(
    private productosService: ProductosService,
    private compraService: CompraService
  ) {}

  toggleCarrito() {
    this.carritoCollapsed = !this.carritoCollapsed;
  }

ngOnInit(): void {
  

  // Cargar carrito guardado
  const guardado = localStorage.getItem("carrito");
  this.carrito = guardado ? JSON.parse(guardado) : [];
  this.calcularTotal();

  // Cargar productos
  this.productosService.productos$.subscribe({
    next: (data) => {
      this.productos = data;

      // 🔥 Filtramos aquí (Angular no deja hacerlo en HTML)
      this.menu = data.filter(p => p.categoria === 'Menu');
      this.platosCarta = data.filter(p => p.categoria === 'Plato_a_la_Carta');
      this.bebidas = data.filter(p => p.categoria === 'Bebida');

      this.loading = false;
    },
    error: () => {
      this.loading = false;
    }
  });

  this.productosService.cargarProductos();
}


  // ============================
  // CARRITO
  // ============================

agregarAlCarrito(producto: Producto) {
  const item = this.carrito.find(i => i.productoId === producto.id);

  if (item) {
    item.cantidad++;
  } else {
    this.carrito.push({
      productoId: producto.id,
      cantidad: 1
    });
  }

  this.guardarCarrito();
  this.calcularTotal();
}


 cambiarCantidad(producto: Producto, cantidad: number) {
  const item = this.carrito.find(i => i.productoId === producto.id);
  if (item) {
    item.cantidad = cantidad;
  }
  this.guardarCarrito();
  this.calcularTotal();
}


 quitarDelCarrito(producto: Producto) {
  this.carrito = this.carrito.filter(i => i.productoId !== producto.id);
  this.guardarCarrito();
  this.calcularTotal();
}


  calcularTotal() {
    this.total = this.carrito.reduce((sum, item) => {
      const prod = this.productos.find(p => p.id === item.productoId);
      return sum + (prod?.precio || 0) * item.cantidad;
    }, 0);
  }

  getProducto(id: number) {
    return this.productos.find(p => p.id === id);
  }

  getNombreProducto(id: number) {
    return this.getProducto(id)?.nombre || "Producto";
  }

  // ============================
  // CONFIRMAR COMPRA
  // ============================

  confirmarCompra() {

    if (this.carrito.length === 0) {
      Swal.fire('Carrito vacío', 'Agrega productos antes de comprar.', 'warning');
      return;
    }

    if (!this.medioPago) {
      Swal.fire('Selecciona un medio de pago', '', 'info');
      return;
    }

    // Construir detalle visual
    const detalleHtml = this.carrito.map(item => {
      const prod = this.getProducto(item.productoId);
      return `<p>${prod?.nombre} — ${item.cantidad} x S/ ${prod?.precio}</p>`;
    }).join('');

    Swal.fire({
      title: '¿Confirmar compra?',
      html: `
        <h4>Detalle:</h4>
        ${detalleHtml}
        <hr>
        <h3>Total: <strong>S/ ${this.total.toFixed(2)}</strong></h3>
        <p>Método de pago: <strong>${this.medioPago}</strong></p>
      `,
      showCancelButton: true,
      confirmButtonText: 'Sí, comprar',
      cancelButtonText: 'Cancelar'
    }).then(res => {
      if (res.isConfirmed) {
        this.realizarCompra();
      }
    });

  }

  realizarCompra() {
    const token = localStorage.getItem("token");
    const idUsuarioString = localStorage.getItem("idUsuario");

    if (!token || !idUsuarioString) {
      Swal.fire('Debes iniciar sesión', '', 'error');
      return;
    }

    const idUsuario = Number(idUsuarioString);
    if (isNaN(idUsuario)) {
      Swal.fire('ID de usuario inválido', '', 'error');
      return;
    }

    const detallesDTO = this.carrito.map(item => ({
      idProducto: item.productoId,
      cantidad: item.cantidad
    }));

    this.compraService.comprar(idUsuario, detallesDTO, this.medioPago).subscribe({
      next: (resp) => {

        this.qrData = resp.qrData;
        this.carrito = [];
        localStorage.removeItem("carrito");
        this.calcularTotal();

        Swal.fire('Compra exitosa', 'Gracias por tu compra', 'success');
      },
      error: (err) => {
        console.error(err);
        Swal.fire('Error', 'No se pudo procesar la compra', 'error');
      }
    });
  }

  guardarCarrito() {
  localStorage.setItem("carrito", JSON.stringify(this.carrito));
}

}
