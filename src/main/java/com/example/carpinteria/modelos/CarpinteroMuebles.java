package com.example.carpinteria.modelos;


import com.example.carpinteria.interfaces.Carpintero;

public class CarpinteroMuebles extends Carpintero {

    public CarpinteroMuebles(String nombre, String trabajoSolicitado) {
        super(nombre, trabajoSolicitado);
    }

    @Override
    public String realizarTarea() {
        return "Carpintero de Muebles " + nombre +
                " fabrica el mueble solicitado: " +
                trabajoSolicitado;
    }
}
