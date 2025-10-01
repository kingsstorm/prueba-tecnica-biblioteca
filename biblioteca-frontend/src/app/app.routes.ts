import { Routes } from '@angular/router';
import { ListarCategoriasComponent } from './componentes/categorias/listar-categorias/listar-categorias.component';
import { ListarLibrosComponent } from './componentes/libros/listar-libros/listar-libros.component';
import { LoginComponent } from './auth/login/login/login.component';
import { AuthGuard } from './core/guards/auth.guard';
import { LoginGuard } from './core/guards/login.guard';

export const routes: Routes = [
  { path: 'login', component: LoginComponent, canActivate: [LoginGuard] },
  { path: '', redirectTo: '/libros', pathMatch: 'full' }, // por defecto después de login
  { path: 'libros', component: ListarLibrosComponent, canActivate: [AuthGuard] },
  { path: 'categorias', component: ListarCategoriasComponent, canActivate: [AuthGuard] },
  { path: '**', redirectTo: '/libros' }
];
