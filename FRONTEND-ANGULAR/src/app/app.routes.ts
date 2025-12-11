import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { InicioComponent } from './pagina/inicio/inicio.component';
import { LoginComponent } from './pagina/login/login.component';
import { RegistroComponent } from './pagina/registro/registro.component';
import { MenuComponent } from './pagina/menu/menu.component';
import { PedidosComponent } from './pagina/mis-pedidos/mis-pedidos.component';
import { authGuard } from './auth-guard';
import { AdminGuard } from './pagina/guards/admin-guard';
import { AdminLayoutComponent } from './pagina/layouts/admin-layout/admin-layout.component';
import { PedidoComponent } from './pagina/admin/pedido/pedido.component';


export const routes: Routes = [
  { path: '', component: InicioComponent },
  { path: 'login', component: LoginComponent },
  { path: 'registro', component: RegistroComponent },
  { path: 'menu', component: MenuComponent },
  { path: 'mis-pedidos', component: PedidosComponent },
  { path: 'contacto', loadComponent: () => import('./pagina/contacto/contacto.component').then(m => m.ContactoComponent) },
  {path: 'perfil', loadComponent: () => import('./pagina/perfil/perfil.component').then(m => m.PerfilComponent), canActivate: [authGuard]},
  {
    path: 'admin',
    component: AdminLayoutComponent,
    canActivate: [AdminGuard],
    children: [
      { path: '', pathMatch: 'full', redirectTo: 'reservas' },
      { path: '', loadComponent: () => import('./pagina/admin/pedido/pedido.component').then(m => m.PedidoComponent) },
      { path: 'menus', loadComponent: () => import('./pagina/admin/menus/menus.component').then(m => m.MenusComponent) },
      { path: 'usuarios', loadComponent: () => import('./pagina/admin/usuarios/usuarios.component').then(m => m.UsuariosComponent) },
      { path: 'pedido', loadComponent: () => import('./pagina/admin/pedido/pedido.component').then(m => m.PedidoComponent) }
    ]
  },
{
    path: 'mozo',
    loadComponent: () => import('./pagina/mozo/mozo.component').then(m => m.MozoComponent)
  }


];
@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }