package com.itsqmet.service;

import com.itsqmet.entity.Libro;
import com.itsqmet.entity.Usuario;
import com.itsqmet.repository.UsuarioRepository;
import com.itsqmet.roles.Rol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioRepository usuarioRepository;

    //LEER
    public List<Usuario> mostrarUsuario(){
        return usuarioRepository.findAll();
    }

    //BUSCAR POR ID
    public Optional<Usuario> buscarUsuarioById(Long id){
        return usuarioRepository.findById(id);
    }

    //GUARDAR PRODUCTO
    public Usuario guardarUsuario(Usuario usuario){
        //ENCRIPTAR LA CONTRASEÑA ANTES DE GUARDAR
        String passwordEncriptada = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passwordEncriptada);
        //ASIGNAR EL ROL DE ESTUDIANTE POR DEFAULT
        usuario.setRol(Rol.ROLE_ESTUDIANTE);
        return usuarioRepository.save(usuario);
    }

    //ACTUALIZAR PRODUCTO
    public Usuario actualizarUsuario(Long id,Usuario usuario){
        Usuario usuarioExistente = buscarUsuarioById(id)
                .orElseThrow(()-> new RuntimeException("Usuario no existe"));
        usuarioExistente.setNombre(usuario.getNombre());
        usuarioExistente.setUsername(usuario.getUsername());
        //ACTUALIZAR EL PASSWORD SOLO SI EL USUARIO LA CAMBIA
        if(usuario.getPassword()!= null && !usuario.getPassword().isBlank()){
            usuarioExistente.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        return usuarioRepository.save(usuarioExistente);

    }

    //ELIMINAR PRODUCTO
    public void eliminarUsuario(Long id){
        com.itsqmet.entity.Usuario usuario = buscarUsuarioById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"Usuario no existe"
                ));
        usuarioRepository.delete(usuario);

    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //BUSCAR EL USUARIO
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("Usuario no existe: " +username));
        //USAR BUILDER PARA CONSTRUIR UN OBJETO AL QUE SE CONOCE COMO OBJETO AUTENTICADO
        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .authorities(usuario.getRol().name())
                .build();
    }
}
