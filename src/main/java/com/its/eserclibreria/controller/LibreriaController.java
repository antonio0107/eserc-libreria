package com.its.eserclibreria.controller;

import com.its.eserclibreria.entity.Libro;
import com.its.eserclibreria.service.LibreriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/libri")
public class LibreriaController {

    @Autowired
    LibreriaService libreriaService;

    @GetMapping("/scaffale")
    public List<Libro> getAll() {
        return libreriaService.getAll();
    }

    @GetMapping("/ricerca-libro/{codice}")
    public String viewLibro(@PathVariable int codice) {
        return libreriaService.viewLibro(codice);
    }

    @PostMapping("/nuovo-libro")
    public String pubblica(@RequestBody Libro libro) {
        return libreriaService.pubblica(libro);
    }

    @GetMapping("/rimuovi-libro/{codice}")
    public String removeByCodice(@PathVariable int codice) {
        return libreriaService.removeByCodice(codice);
    }
}


