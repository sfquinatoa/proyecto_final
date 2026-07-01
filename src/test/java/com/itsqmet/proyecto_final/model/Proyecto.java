package com.itsqmet.proyecto_final.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import javax.naming.Name;

@Entity
@Table (name = "proyectos")
public class Proyecto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "El campo normbre es oblogatorio")
    @Column (unique = true, nullable = false)
    private String nombre;

    @NotBlank(message = "El campo descripcion es oblogatorio")
    @Column (unique = true, nullable = false)
    private String descripcion;

    @NotBlank(message = "El campo estado  es oblogatorio")
    @Column (unique = true, nullable = false)
    private String estado;
}
