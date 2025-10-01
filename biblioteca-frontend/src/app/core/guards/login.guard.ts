import {inject, Injectable} from '@angular/core';
import {CanActivate, Router} from '@angular/router';
import {AuthService} from '../servicios/auth.service';

@Injectable({ providedIn: 'root' })
export class LoginGuard implements CanActivate {
  private auth = inject(AuthService);
  private router = inject(Router);

  canActivate(): boolean {
    if (this.auth.isLoggedIn()) {
      this.router.navigate(['/libros']);
      return false;
    }
    return true;
  }
}
