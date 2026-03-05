package com.example.carpinteria.modelos;


import com.example.carpinteria.interfaces.Carpintero;

public class CarpinteroObra extends Carpintero {

    public CarpinteroObra(String nombre, String trabajoSolicitado) {
        super(nombre, trabajoSolicitado);
    }

    @Override
    public String realizarTarea() {
        return "Carpintero de Obra " + nombre +
                " trabaja en construcción realizando: " +
                trabajoSolicitado;
    }
}
