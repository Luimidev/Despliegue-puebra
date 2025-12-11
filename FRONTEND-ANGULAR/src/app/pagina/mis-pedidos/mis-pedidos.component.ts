import { Component, OnInit, Inject, PLATFORM_ID } from '@angular/core';
import { PedidoService } from '../../services/pedido.Service';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { RouterModule } from '@angular/router';
import { Observable, of } from 'rxjs';
import { tap } from 'rxjs/operators';

@Component({
  selector: 'app-pedidos',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './mis-pedidos.component.html',
  styleUrls: ['./mis-pedidos.component.css']
})
export class PedidosComponent implements OnInit {
   qrEncode(data: string): string {
    return encodeURIComponent(data);
  }

  pedidos$: Observable<any[]> = of([]); 
  boletaSeleccionada: any = null;
  cargando = true; // Indicador de carga

  constructor(
    private pedidoService: PedidoService,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {}

  ngOnInit(): void {
    if (isPlatformBrowser(this.platformId)) {
      const idUsuarioStr = localStorage.getItem('idUsuario') ?? localStorage.getItem('id');
      if (idUsuarioStr) {
        const idUsuario = Number(idUsuarioStr);
        this.pedidos$ = this.pedidoService.getPedidos(idUsuario)
          .pipe(
            tap(() => this.cargando = false) // Cuando llegan los datos, ocultamos "cargando"
          );
      } else {
        console.error('⚠ No se encontró idUsuario en localStorage');
        this.cargando = false;
      }
    }
  }

  abrirBoleta(boleta: any) {
    this.boletaSeleccionada = boleta;
  }

  cerrarBoleta() {
    this.boletaSeleccionada = null;
  }
  encode(data: string): string {
  return encodeURIComponent(data);
}

}
