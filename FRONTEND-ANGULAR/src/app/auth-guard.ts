import { inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { CanActivateFn, Router } from '@angular/router';

export const authGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);
  const platformId = inject(PLATFORM_ID);

  // En SSR (no navegador) evitar usar localStorage
  if (!isPlatformBrowser(platformId)) {
    return true;
  }

  // Verificamos si hay token guardado luego del login
  const isLoggedIn = localStorage.getItem('token');

  if (isLoggedIn) {
    return true; // ✅ acceso permitido
  } else {
    alert('Debes iniciar sesión para acceder a la generación de boletas.');
    router.navigate(['/login']); // 🔒 redirige al login
    return false;
  }
};

