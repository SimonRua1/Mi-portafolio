package com.example.carpinteria.controller;

import com.example.carpinteria.interfaces.Carpintero;
import com.example.carpinteria.modelos.CarpinteroGeneral;
import com.example.carpinteria.modelos.CarpinteroMuebles;
import com.example.carpinteria.modelos.CarpinteroObra;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CarpinteroController {


    @GetMapping("/")
    public String inicio() {
        return "index";
    }


    @GetMapping("/carpinteros")
    public String mostrarTrabajos(Model model) {

        List<Carpintero> lista = new ArrayList<>();
        lista.add(new CarpinteroGeneral("Juan", "Reparación de puertas"));
        lista.add(new CarpinteroMuebles("Pedro", "Mesa de comedor"));
        lista.add(new CarpinteroObra("Carlos", "Instalación de marcos"));

        // Enviamos los datos al modelo para que Thymeleaf los use
        model.addAttribute("trabajadores", lista);
        model.addAttribute("tituloPagina", "Gestión de Carpintería Profesional");

        return "vista1";
    }
}