package com.pruebatecnica.biblioteca_backend.excepciones;

import com.pruebatecnica.biblioteca_backend.dto.ApiError;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class ManejadorExcepcionesGlobal{


    /**
     * Excepcion global
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> excepcionGlobal(Exception ex, HttpServletRequest request) {

        ApiError apiError = new ApiError(
                ex.getLocalizedMessage(),
                "Error interno en el servidor, vuelva a intentarlo.",
                request.getRequestURL().toString(),
                request.getMethod(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiError);
    }

    /**
     * Aqui manejo la excepcion runtime
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> manejarRuntime(RuntimeException ex, HttpServletRequest request) {

        ApiError apiError = new ApiError(
                ex.getLocalizedMessage(),
                "Ha ocurrido un error inesperado. Por favor intente nuevamente más tarde.",
                request.getRequestURL().toString(),
                request.getMethod(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiError);
    }

    /**
     * Excepcion que se lanza para las validaciones
     * Ejemplo: el @NotBlank, si el campo viene en blanco se lanza esta excepcion con el mensaje puesto en la entidad en el @
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> manejarMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request) {

        List<String> errores = ex.getAllErrors().stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

        String mensajeError = String.join(" | ", errores);

        ApiError apiError = new ApiError(
                ex.getLocalizedMessage(),
                mensajeError,
                request.getRequestURL().toString(),
                request.getMethod(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

    /**
     * aqui manejo las excepciones de violacion de restricciones en las validaciones en los parametros
     * ejemplo: @PAthVariable, @RequestPAram y en jpa
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<?> manejarViolacionRestriccion(ConstraintViolationException ex, HttpServletRequest request) {

        List<String> errores = ex.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .toList();

        String mensajeError = String.join(" | ", errores);

        ApiError apiError = new ApiError(
                ex.getLocalizedMessage(),
                mensajeError,
                request.getRequestURL().toString(),
                request.getMethod(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

    //Aquí ya manejo mis excepciones personalizadas

    /**
     * Esta excepción se lanza cuando no se encuentra un recurso
     */
    @ExceptionHandler(RecursoNoEncontradoExcepcion.class)
    public ResponseEntity<?> manejarRecursoNoEncontrado(RecursoNoEncontradoExcepcion ex, HttpServletRequest request) {

        ApiError apiError = new ApiError(
                ex.getLocalizedMessage(),
                ex.getMessage(),
                request.getRequestURL().toString(),
                request.getMethod(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);
    }

    /**
     * Esta excepción se lanza cuando se trata de realizar una operacion inválida
     */
    @ExceptionHandler(OperacionInvalidaExcepcion.class)
    public ResponseEntity<?> manejarOperacionInvalida(OperacionInvalidaExcepcion ex, HttpServletRequest request) {

        ApiError apiError = new ApiError(
                ex.getLocalizedMessage(),
                ex.getMessage(),
                request.getRequestURL().toString(),
                request.getMethod(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }
}
