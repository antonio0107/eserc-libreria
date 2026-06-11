package com.its.eserclibreria.service;

import com.its.eserclibreria.entity.Libro;

import java.util.List;

public interface LibreriaService {
    List<Libro> getAll();

    String pubblica(Libro libro);

    String removeByCodice(int codice);

    String viewLibro(int codice);
}
