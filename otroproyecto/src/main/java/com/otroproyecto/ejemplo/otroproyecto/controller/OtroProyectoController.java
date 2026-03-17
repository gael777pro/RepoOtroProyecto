package com.otroproyecto.ejemplo.otroproyecto.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class OtroProyectoController {
    @GetMapping("/hola")
    public String otroProyecto() {
        return "HOLA PROYECTO NEFAASTO";
    }
    
}
