package com.pruebatecnica.biblioteca_backend.servicios;

import com.pruebatecnica.biblioteca_backend.dto.LibroDTO;

import java.util.List;

public interface LibroServicio {

    List<LibroDTO> listar();

    LibroDTO buscarPorId(long id);

    LibroDTO guardar (LibroDTO libro);

    LibroDTO actualizar (long id, LibroDTO libroActualizado);

    LibroDTO eliminar (long id);
}
