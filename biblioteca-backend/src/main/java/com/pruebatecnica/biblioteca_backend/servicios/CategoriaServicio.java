package com.pruebatecnica.biblioteca_backend.servicios;

import com.pruebatecnica.biblioteca_backend.dto.CategoriaDTO;
import com.pruebatecnica.biblioteca_backend.persistencia.modelo.Categoria;

import java.util.List;

public interface CategoriaServicio {

    List<CategoriaDTO> listar();

    CategoriaDTO buscarPorId(long id);

    CategoriaDTO guardar (CategoriaDTO categoria);

    CategoriaDTO actualizar (long id, CategoriaDTO categoriaActualizada);

    CategoriaDTO eliminar (long id);

    /**
     * Expongo esta función de utileria aquí para que pueda ser usada desde libro para evitar duplicidad de codigo
     */
    Categoria obtenerCategoriaPorId(long id);
}
