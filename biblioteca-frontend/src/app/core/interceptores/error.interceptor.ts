import { HttpInterceptorFn, HttpErrorResponse } from '@angular/common/http';
import { catchError, throwError } from 'rxjs';
import { ApiError } from '../modelos/api-error.model';

export const errorInterceptor: HttpInterceptorFn = (req, next) => {
  return next(req).pipe(
    catchError((error: HttpErrorResponse) => {
      let mensajeError = 'Ocurrió un error desconocido';

      if (error.error && typeof error.error === 'object') {

        const apiError = error.error as ApiError;
        mensajeError = apiError.mensaje || apiError.mensajeBackend || 'Error en el servidor';
      } else if (error.error instanceof ErrorEvent) {

        mensajeError = `Error: ${error.error.message}`;
      } else if (error.message) {

        mensajeError = error.message;
      }

      console.error('Error capturado:', {
        status: error.status,
        mensaje: mensajeError,
        error: error.error
      });

      return throwError(() => ({
        mensaje: mensajeError,
        status: error.status,
        apiError: error.error as ApiError
      }));
    })
  );
};
