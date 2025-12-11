import { Component, OnInit } from '@angular/core';
import { RouterLink, RouterLinkActive } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';
import { NgIf } from '@angular/common';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink, RouterLinkActive, NgIf],
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent implements OnInit {

  isLoggedIn: boolean = false;
  user: any = null;

  constructor(private authService: AuthService, private router: Router) { }

  ngOnInit(): void {
    // Suscribirse al BehaviorSubject para cambios en el login
    this.authService.loggedIn$.subscribe(logged => {
      this.isLoggedIn = logged;
      this.user = logged ? this.authService.getUser() : null;
    });
  }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']); // Redirige al login
  }
}
