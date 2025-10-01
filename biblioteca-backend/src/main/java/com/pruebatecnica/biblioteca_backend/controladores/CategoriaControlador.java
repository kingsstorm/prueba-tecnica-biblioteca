package com.pruebatecnica.biblioteca_backend.controladores;

import com.pruebatecnica.biblioteca_backend.dto.CategoriaDTO;
import com.pruebatecnica.biblioteca_backend.servicios.CategoriaServicio;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CategoriaControlador {

    private final CategoriaServicio categoriaServicio;

    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> listar() {
        return ResponseEntity.ok(categoriaServicio.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> buscarPorId (@PathVariable long id) {
        return ResponseEntity.ok(categoriaServicio.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> crear(@Valid @RequestBody CategoriaDTO categoria) {
        CategoriaDTO categoriaNueva = categoriaServicio.guardar(categoria);
        return new ResponseEntity<>(categoriaNueva, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> actualizar(@PathVariable long id, @Valid @RequestBody CategoriaDTO categoria) {
        return ResponseEntity.ok(categoriaServicio.actualizar(id, categoria));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CategoriaDTO> eliminar(@PathVariable long id) {
        return ResponseEntity.ok(categoriaServicio.eliminar(id));
    }
}
