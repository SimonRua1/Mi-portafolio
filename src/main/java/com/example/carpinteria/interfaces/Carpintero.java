package com.example.carpinteria.interfaces;

public abstract class Carpintero {

    protected String nombre;
    protected String trabajoSolicitado;

    public Carpintero(String nombre, String trabajoSolicitado) {
        this.nombre = nombre;
        this.trabajoSolicitado = trabajoSolicitado;
    }

    // Metodo abstracto
    public abstract String realizarTarea();
}