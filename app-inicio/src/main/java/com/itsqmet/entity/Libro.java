package com.itsqmet.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//CONSTRUCTORES -GETTERS Y SETTERS
@AllArgsConstructor
@NoArgsConstructor

@Entity
public class Libro {

    @Id //clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)  //AUTOINCREMENTABLE
    private Long id;

    @Size(min=5, max = 30)
    private String titulo;

    @NotNull
    @Pattern(regexp = "^(?=(?:[^0-9]*[0-9]){10}(?:(?:[^0-9]*[0-9]){3})?$)[\\d-]+$") //regexP : P para intelij
    private String ISBN;


    @Size(min = 10, max = 20)
    private String descripcion;

    @Min(value=1)
    @Max(value=400)
    private int stock;

    /*@AssertTrue
    private boolean condiciones;
    @DataTimeFormat(pattern= "yyyy-mm-dd")*/

}


