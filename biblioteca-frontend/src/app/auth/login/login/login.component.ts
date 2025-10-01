import { Component, inject } from '@angular/core';
import { AuthService } from '../../../core/servicios/auth.service';
import { Router } from '@angular/router';
import {FormsModule} from '@angular/forms';
import {NgIf} from '@angular/common';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  standalone: true,
  imports: [
    FormsModule,
    NgIf
  ],
  styleUrls: ['./login.component.scss']
})
export class LoginComponent {
  usuario = ''; // lo usamos como username
  clave = '';
  error: string | null = null;

  private auth = inject(AuthService);
  private router = inject(Router);

  onSubmit() {
    this.error = null;

    if (!this.usuario || !this.clave) {
      this.error = 'Debe ingresar usuario y contraseña';
      return;
    }

    this.auth.login({ username: this.usuario, password: this.clave })
      .subscribe({
        next: () => this.router.navigate(['/libros']),
        error: err => this.error = err.error?.message || 'Usuario o contraseña incorrectos'
      });
  }
}
