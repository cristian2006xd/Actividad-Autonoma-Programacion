package com.itsqmet.controlador;

import com.itsqmet.entity.Libro;
import com.itsqmet.entity.Usuario;
import com.itsqmet.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/usuarios")
public class usuarioController {

    @Autowired
    private UsuarioService usuarioService;

    //LEER
    @GetMapping
    public String listaUsuarios(Model model){
        List<Usuario> usuarios = usuarioService.mostrarUsuario();
        model.addAttribute("usuarios", usuarios);
        return "pages/listaUsuario";
    }

    //GUARDAR
    @GetMapping("/formUsuario")
    public String formularioUsuario(Model model){
        Usuario usuario = new Usuario();
        model.addAttribute("usuario" , usuario);
        return "pages/formUsuario";
    }

    @PostMapping("/registrarUsuario")
    public String guardarUsuario(Usuario usuario){
        if (usuario.getId() != null) {
            usuarioService.actualizarUsuario(usuario.getId(), usuario);
        } else {
            usuarioService.guardarUsuario(usuario);
        }
        return "redirect:/usuarios";
    }

    //ACTUALIZAR
    @GetMapping("/editarUsuario/{id}")
    public String actualizarUsuario(@PathVariable Long id, Model model){
        Optional<Usuario> usuario = usuarioService.buscarUsuarioById(id);
        model.addAttribute("usuario", usuario);
        return "pages/formUsuario";
    }

    //ELIMINAR
    @DeleteMapping("/eliminarUsuario/{id}")
    public String eliminarUsuario(@PathVariable Long id){
        usuarioService.eliminarUsuario(id);
        return "redirect:/usuarios";
    }
}
