package com.its.eserclibreria.service.serviceimpl;

import com.its.eserclibreria.entity.Libro;
import com.its.eserclibreria.service.LibreriaService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibreriaServiceImpl implements LibreriaService {


    private List<Libro> libri = new ArrayList<>();
    public LibreriaServiceImpl(){
        libri.add(new Libro( "Ghiaccio Bollente", "Gino Fastidio", 1));
        libri.add(new Libro("La donna nuda con le mani in tasca", "Piero Pelù", 2));

    }

    @Override
    public List<Libro> getAll() {
        return libri;
    }

    @Override
    public String pubblica(Libro libro) {
        boolean libroTrovato = false;
        String msg = "";
        if (libro != null) {
            for (Libro libroLista : libri) {
                if (libro.getCodice() == libroLista.getCodice()) {
                    msg = "Codice libro già presente. Inserire nuovo codice.";
                    libroTrovato = true;
                    break;
                }
            }
            if (!libroTrovato) {
                if (libro.getCodice() > 0 && libro.getNome() != null && libro.getAutore() != null) {
                    libri.add(libro);
                    msg = "Studente registrato con successo!";
                } else {
                    msg = "Impossibile registrare studente: valorizzare tutti i campi e inserire un codice valido (> 0)!";
                }
            }
        } else msg = "Impossibile registrare Studente con valori non specificati.";

        return msg;
    }
}
