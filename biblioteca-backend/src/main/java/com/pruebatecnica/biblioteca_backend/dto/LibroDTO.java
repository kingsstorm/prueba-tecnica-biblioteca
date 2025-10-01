package com.pruebatecnica.biblioteca_backend.dto;

import com.pruebatecnica.biblioteca_backend.persistencia.modelo.Libro;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class LibroDTO {

    private long id;

    private String titulo;

    private String isbn;

    private String autor;

    private String editorial;

    private LocalDate fechaPublicacion;

    private CategoriaDTO categoria;

    @Builder
    public LibroDTO(Libro libro) {
        this.id = libro.getId();
        this.titulo = libro.getTitulo();
        this.isbn = libro.getIsbn();
        this.autor = libro.getAutor();
        this.editorial = libro.getEditorial();
        this.fechaPublicacion = libro.getFechaPublicacion();
        this.categoria = new CategoriaDTO(libro.getCategoria());
    }
}
