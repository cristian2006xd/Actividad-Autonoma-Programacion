package com.itsqmet.controlador;

import com.itsqmet.entity.Libro;
import com.itsqmet.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/libros")
public class libroController {

    @Autowired
    private LibroService libroService;


    //LEER
    @GetMapping
    public String listaLibros(@RequestParam(name = "buscarLibro", required = false, defaultValue = "") String buscarLibro, Model model){

        List<Libro> libros = libroService.buscarLibroByTitulo(buscarLibro);

        model.addAttribute("buscarLibro", buscarLibro);
        model.addAttribute("libros", libros);

        return "pages/librosLista";

    }


    //GUARDAR
    @GetMapping("/formLibro")
    public String formularioLibro(Model model){
        Libro libro = new Libro();

        model.addAttribute("libro" , libro);
        return "pages/libroForm";

    }

    @PostMapping("/registrarLibro")
    public String guardarLibro(@Valid @ModelAttribute Libro libro){
        libroService.guardarLibro(libro);

        return "redirect:/libros";

    }

    //ACTUALIZAR
    @GetMapping("/editarLibro/{id}")
    public String actualizarLibro(@PathVariable Long id, Model model){
        Optional<Libro> libro = libroService.buscarLibroById(id);

        model.addAttribute("libro", libro);

        return "pages/libroForm";
    }


    //ELIMINAR
    @DeleteMapping("/eliminarLibro/{id}")
    public String deleteLibro(@PathVariable Long id){

        libroService.eliminarLibro(id);
        return "redirect:/libros";

    }

}
