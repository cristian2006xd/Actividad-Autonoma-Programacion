package com.itsqmet.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class indexController {
    //GET: Visualizar informacion -READ
    //POST: Enviar informacion -CREATE -INSERT
    //PUT: Actualizar info -UPDATE
    //DELETE: Eliminar info -DELETE

    @GetMapping("/index")
    //METODO
    public String home(){
        return "index";
    }
}

    /*@GetMapping("/saludo")

    public String saludar(@RequestParam String nombre, Model model){
        model.addAttribute("nombre", nombre);
        return "index";
    }*/


