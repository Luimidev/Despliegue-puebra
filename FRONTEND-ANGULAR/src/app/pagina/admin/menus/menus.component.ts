import { Component, OnInit } from '@angular/core';
import { Producto, ProductosService } from '../../../services/producto.service.js';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-menus',
  imports: [CommonModule, FormsModule],
  templateUrl: './menus.component.html',
  styleUrls: ['./menus.component.css'],
  standalone: true
})
export class MenusComponent implements OnInit {
  productos: Producto[] = [];
  productoSeleccionado: Producto = { categoria: 'Menu', nombre: '', precio: 0, cantidad: 0, descripcion: '', entrada: '', platoFondo: '', imgURL: '' };
  modoEdicion: boolean = false;

  constructor(private productosService: ProductosService) {}

  ngOnInit(): void {
    this.cargarProductos();
  }

  cargarProductos(): void {
    this.productosService.obtenerProductos().subscribe(data => this.productos = data);
  }

  abrirModalAgregar(): void {
    this.modoEdicion = false;
    this.productoSeleccionado = { categoria: 'Menu', nombre: '', precio: 0, cantidad: 0, descripcion: '', entrada: '', platoFondo: '', imgURL: '' };
    const modal = new (window as any).bootstrap.Modal(document.getElementById('productoModal'));
    modal.show();
  }

  abrirModalEditar(producto: Producto): void {
    this.modoEdicion = true;
    this.productoSeleccionado = { ...producto };
    const modal = new (window as any).bootstrap.Modal(document.getElementById('productoModal'));
    modal.show();
  }

  guardarProducto(): void {
    if (this.modoEdicion && this.productoSeleccionado.id) {
      this.productosService.actualizarProducto(this.productoSeleccionado.id, this.productoSeleccionado)
        .subscribe(() => this.cargarProductos());
    } else {
      this.productosService.crearProducto(this.productoSeleccionado)
        .subscribe(() => this.cargarProductos());
    }
    const modal = (window as any).bootstrap.Modal.getInstance(document.getElementById('productoModal'));
    modal.hide();
  }

  eliminarProducto(id: number): void {
    if (confirm('¿Desea eliminar este producto?')) {
      this.productosService.eliminarProducto(id).subscribe(() => this.cargarProductos());
    }
  }
}
