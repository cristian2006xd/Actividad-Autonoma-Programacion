package com.itsqmet.service;

import com.itsqmet.entity.Libro;
import com.itsqmet.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    //LEER
    public List<Libro> mostrarLibros(){
    return libroRepository.findAll();
    }

    //BUSCAR POR ID
    public Optional<Libro> buscarLibroById(Long id){
        return libroRepository.findById(id);
    }

    //BUSCAR POR TITULO
    public List<Libro> buscarLibroByTitulo(String buscarLibro){
        if(buscarLibro == null || buscarLibro.isEmpty()){
            return libroRepository.findAll();
        }else{
            return libroRepository.findByTituloContainingIgnoreCase(buscarLibro);
        }
    }

    //GUARDAR PRODUCTO
    public Libro guardarLibro(Libro libro){
        libroRepository.save(libro);
        return libro;
    }

    //ACTUALIZAR PRODUCTO
    public Libro actualizarLibro(Long id,Libro libro){
        Libro libroExistente = buscarLibroById(id)
                .orElseThrow(()-> new RuntimeException("Libro no existe"));

        libroExistente.setTitulo(libro.getTitulo());
        libroExistente.setISBN(libro.getISBN());
        libroExistente.setDescripcion(libro.getDescripcion());
        libroExistente.setStock(libro.getStock());

        return libroRepository.save(libroExistente);

    }

    //ELIMINAR PRODUCTO
    public void eliminarLibro(Long id){
        Libro libro = buscarLibroById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"Libro no existe"
                ));

        libroRepository.delete(libro);
    }


}
