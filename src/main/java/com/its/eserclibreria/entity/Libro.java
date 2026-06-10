package com.its.eserclibreria.entity;

public class Libro {
    private String nome;
    private String autore;
    private int codice;

    public Libro(){

    }
    public Libro(String nome, String autore, int codice){
        this.nome= nome;
        this.autore= autore;
        this.codice= codice;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public int getCodice() {
        return codice;
    }

    public void setCodice(int codice) {
        this.codice = codice;
    }


}
