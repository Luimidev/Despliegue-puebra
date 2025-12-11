import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-registro',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './registro.component.html',
  styleUrls: ['./registro.component.css']
})
export class RegistroComponent {

  user = {
    nombre: '',
    apellido: '',
    email: '',
    password: '',
    confirmPassword: ''
  };

  message: string = '';
  error: string = '';
  loading: boolean = false;

  constructor(private authService: AuthService, private router: Router) {}

  register() {
    this.error = '';
    this.message = '';

    // Validar contraseñas iguales antes de enviar
    if (this.user.password !== this.user.confirmPassword) {
      this.error = 'Las contraseñas no coinciden.';
      return;
    }

    this.loading = true;

    this.authService.register(this.user).subscribe({
      next: (res) => {
        this.loading = false;
        console.log('Respuesta del backend:', res);

        // Leer mensaje desde el backend
        const backendMessage = res?.message || 'Usuario registrado correctamente';
        this.message = `${backendMessage}. Redirigiendo al login...`;

        // Esperar 2 segundos y redirigir
        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 2000);
      },
      error: (err) => {
        this.loading = false;
        console.error('Error en el registro:', err);

        // Mostrar mensaje de error adecuado
        if (err.error?.error) {
          this.error = ` ${err.error.error}`;
        } else if (err.error?.message) {
          this.error = `${err.error.message}`;
        } else {
          this.error = 'Error en el registro. Intenta nuevamente.';
        }
      }
    });
  }
}
