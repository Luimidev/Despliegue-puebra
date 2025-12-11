import { Component, OnInit, Inject, PLATFORM_ID } from '@angular/core';
import { UserService } from '../../services/user.service';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { RouterModule } from '@angular/router';
import { Observable, of } from 'rxjs';

@Component({
  selector: 'app-perfil',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './perfil.component.html',
  styleUrls: ['./perfil.component.css']
})
export class PerfilComponent implements OnInit {
  user$: Observable<any> = of(null); // Observable para los datos
  cargando = true;

  constructor(
    private userService: UserService,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {}

  ngOnInit(): void {
    if (isPlatformBrowser(this.platformId)) {
      const userIdStr = localStorage.getItem('idUsuario');
      if (userIdStr) {
        const userId = Number(userIdStr);
        this.user$ = this.userService.getPerfil(userId);
      } else {
        console.error('No hay userId en localStorage');
        this.cargando = false;
      }
    }
  }
}
