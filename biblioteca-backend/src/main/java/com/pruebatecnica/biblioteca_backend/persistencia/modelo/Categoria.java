package com.pruebatecnica.biblioteca_backend.persistencia.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serializable;
import java.util.List;

/**
 * Clase para las categorías
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Categoria implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private long id;

    @Column(nullable = false)
    @NotBlank(message = "La categoría debe contener un nombre.")
    private String nombre;

    /**
     * Eliminación lógica
     */
    @Column(nullable = false)
    private boolean eliminado;

    @OneToMany(mappedBy = "categoria")
    @ToString.Exclude
    private List<Libro> listaLibros;

    @Builder
    public Categoria(String nombre) {
        this.nombre = nombre;
        this.eliminado = false;
    }
}
