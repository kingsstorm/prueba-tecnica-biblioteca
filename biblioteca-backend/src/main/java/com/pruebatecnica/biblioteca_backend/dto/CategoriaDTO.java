package com.pruebatecnica.biblioteca_backend.dto;

import com.pruebatecnica.biblioteca_backend.persistencia.modelo.Categoria;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CategoriaDTO {

    private long id;

    private String nombre;

    @Builder
    public CategoriaDTO(Categoria categoria) {
        this.id = categoria.getId();
        this.nombre = categoria.getNombre();
    }
}
