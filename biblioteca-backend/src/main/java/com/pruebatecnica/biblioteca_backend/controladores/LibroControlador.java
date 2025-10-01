package com.pruebatecnica.biblioteca_backend.controladores;

import com.pruebatecnica.biblioteca_backend.dto.LibroDTO;
import com.pruebatecnica.biblioteca_backend.servicios.LibroServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class LibroControlador {

    private final LibroServicio libroServicio;

    @GetMapping
    public ResponseEntity<List<LibroDTO>> listar() {
        return ResponseEntity.ok(libroServicio.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LibroDTO> buscarPorId (@PathVariable long id) {
        return ResponseEntity.ok(libroServicio.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<LibroDTO> crear(@Valid @RequestBody LibroDTO libro) {
        LibroDTO libroNuevo = libroServicio.guardar(libro);
        return new ResponseEntity<>(libroNuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LibroDTO> actualizar(@PathVariable long id, @Valid @RequestBody LibroDTO libro) {
        return ResponseEntity.ok(libroServicio.actualizar(id, libro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LibroDTO> eliminar(@PathVariable long id) {
        return ResponseEntity.ok(libroServicio.eliminar(id));
    }
}
