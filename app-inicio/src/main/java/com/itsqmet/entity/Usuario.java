package com.itsqmet.entity;

import com.itsqmet.roles.Rol;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Usuario {

        @Id //clave primaria
        @GeneratedValue(strategy = GenerationType.IDENTITY)  //AUTOINCREMENTABLE
        private Long id;

        private String nombre;
        private String username;
        private String password ;

        @Enumerated(EnumType.STRING)
        public Rol rol;
}
