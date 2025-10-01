package com.pruebatecnica.biblioteca_backend.persistencia.modelo;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Clase para los libros
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Libro implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private long id;

    @Column(nullable = false)
    @NotBlank(message = "El libro debe contener un título.")
    private String titulo;

    @Column()
    private String isbn;

    @Column(nullable = false)
    @NotBlank(message = "El libro debe contener un autor.")
    private String autor;

    @Column(nullable = false)
    @NotBlank(message = "El libro debe contener una editorial.")
    private String editorial;

    @Column(nullable = false)
    @NotNull(message = "El libro debe contener una fecha de publicación.")
    private LocalDate fechaPublicacion;

    @ManyToOne
    @ToString.Exclude
    @NotNull(message = "El libro debe estar asociado a una categoría.")
    private Categoria categoria;

    /**
     * Eliminación lógica
     */
    @Column(nullable = false)
    private boolean eliminado;

    @Builder
    public Libro (String titulo, String isbn, String  autor,
                  String editorial, LocalDate fechaPublicacion, Categoria categoria) {

        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
        this.editorial = editorial;
        this.fechaPublicacion = fechaPublicacion;
        this.categoria = categoria;
        this.eliminado = false;
    }
}
