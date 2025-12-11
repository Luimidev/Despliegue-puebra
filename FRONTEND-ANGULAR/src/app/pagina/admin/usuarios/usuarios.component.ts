import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

interface Usuario {
  id: number;
  nombre: string;
  apellido: string;
  email: string;
  role: string;
}

@Component({
  selector: 'app-usuarios',
  imports: [FormsModule, CommonModule],
  standalone: true,
  templateUrl: './usuarios.component.html',
  styleUrls: ['./usuarios.component.css']
})
export class UsuariosComponent implements OnInit {

  usuarios: Usuario[] = [];

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.obtenerUsuarios();
  }

  obtenerUsuarios() {
    this.http.get<Usuario[]>('http://localhost:8080/api/admin/users')
      .subscribe({
        next: data => this.usuarios = data,
        error: err => console.error('Error al obtener usuarios', err)
      });
  }

  cambiarRol(user: Usuario) {
    this.http.put(`http://localhost:8080/api/admin/users/${user.id}/role`, { role: user.role })
      .subscribe({
        next: () => alert(`Rol de ${user.nombre} actualizado a ${user.role}`),
        error: err => console.error(err)
      });
  }
}
