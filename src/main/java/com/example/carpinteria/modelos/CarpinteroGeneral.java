package com.example.carpinteria.modelos;

import com.example.carpinteria.interfaces.Carpintero;

public class CarpinteroGeneral extends Carpintero {

    public CarpinteroGeneral(String nombre, String trabajoSolicitado) {
        super(nombre, trabajoSolicitado);
    }

    @Override
    public String realizarTarea() {
        return "Carpintero General " + nombre +
                " realiza trabajo general de carpintería: " +
                trabajoSolicitado;
    }
}
