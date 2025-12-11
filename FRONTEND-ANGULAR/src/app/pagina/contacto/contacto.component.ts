import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-contacto',
  imports: [CommonModule, FormsModule],
  templateUrl: './contacto.component.html',
  styleUrl: './contacto.component.css',
  standalone: true
})
export class ContactoComponent {
  nombre: string = '';
  email: string = '';
  mensaje: string = '';
  enviado: boolean = false;
  enviarMensaje() {
    if (!this.nombre || !this.email || !this.mensaje) {
      alert('Por favor completa todos los campos antes de enviar.');
      return;
    }

    // Aquí iría el envío al backend o servicio de correo
    console.log('Mensaje enviado:', { nombre: this.nombre, email: this.email, mensaje: this.mensaje });
    this.enviado = true;

    // Limpiar el formulario
    this.nombre = '';
    this.email = '';
    this.mensaje = '';
  }
}
