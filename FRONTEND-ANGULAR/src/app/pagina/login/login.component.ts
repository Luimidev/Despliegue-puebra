import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {

  email = '';
  password = '';
  mensaje = '';

  constructor(private authService: AuthService, private router: Router) { }

  onLogin(): void {
  if (!this.email || !this.password) {
    this.mensaje = 'Por favor, completa todos los campos.';
    return;
  }

  this.authService.login({ email: this.email, password: this.password }).subscribe({
    next: (response) => {
      if (response.token && response.role && response.email && response.id) {
        // Guardar token y datos
        localStorage.setItem('token', response.token);
        localStorage.setItem('role', response.role);
        localStorage.setItem('email', response.email);
        localStorage.setItem('idUsuario', response.id.toString());

        if (response.idUsuario) {
          localStorage.setItem('idUsuario', response.idUsuario.toString());
        }

        this.mensaje = 'Inicio de sesión exitoso.';

        // Redirigir según rol
        const rol = response.role.toUpperCase();

        if (rol === 'ADMIN') {
          this.router.navigate(['/admin']);
        } else if (rol === 'MOZO') {
          this.router.navigate(['/mozo']); // redirige al panel de mozo
        } else if (rol === 'CLIENTE') {
          this.router.navigate(['/menu']); // cliente normal
        } else {
          this.mensaje = 'Rol desconocido.';
        }
      } else {
        this.mensaje = 'No se recibió el token del servidor.';
      }
    },
    error: () => {
      this.mensaje = 'Correo o contraseña incorrectos.';
    }
  });
}

onRegister() {
    // Redirige a la página de registro
    this.router.navigate(['/registro']);
  }

}
