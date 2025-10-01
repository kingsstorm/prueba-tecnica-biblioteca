import { Injectable } from '@angular/core';
import { Subject } from 'rxjs';

export interface Notificacion {
  mensaje: string;
  tipo: 'success' | 'error' | 'warning' | 'info';
}

@Injectable({
  providedIn: 'root'
})
export class NotificacionService {
  private notificacion$ = new Subject<Notificacion>();

  obtenerNotificaciones() {
    return this.notificacion$.asObservable();
  }

  mostrarExito(mensaje: string): void {
    this.notificacion$.next({ mensaje, tipo: 'success' });
  }

  mostrarError(mensaje: string): void {
    this.notificacion$.next({ mensaje, tipo: 'error' });
  }

  mostrarAdvertencia(mensaje: string): void {
    this.notificacion$.next({ mensaje, tipo: 'warning' });
  }

  mostrarInfo(mensaje: string): void {
    this.notificacion$.next({ mensaje, tipo: 'info' });
  }
}
