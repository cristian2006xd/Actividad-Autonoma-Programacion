package com.itsqmet.controlador;

import com.itsqmet.entity.Usuario;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
public class loginController {

    @GetMapping
    public String login(){
        return "pages/login";
    }

    ///REDIRIGIR POR ROLES
    @GetMapping("/postLogin")
    public String dirigirPorRol(Authentication authentication){
        //OBTENER EL OBJETO USUARIO QUE ACABA DE INICIAR SESION
        User usuario = (User) authentication.getPrincipal();
        //PROCESA LA LISTA DE ROLES O PERMISOS QUE TIENE EL USUARIO
        String role = usuario.getAuthorities().stream()
                .map(grantedAuthority -> grantedAuthority.getAuthority())
                .findFirst()
                .orElse("");
        if (role.equals("ROLE_ADMIN")){
            return "redirect:/admin";
        } else if (role.equals("ROLE_BIBLIOTECARIO")) {
            return "redirect:/libros";
        } else if (role.equals("ROLE_ESTUDIANTE")) {
            return "redirect:/libros";
        }
        return "redirect:/login?error";

    }

}
