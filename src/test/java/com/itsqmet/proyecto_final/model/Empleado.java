package com.itsqmet.proyecto_final.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "empleados")
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El campo nombre es obligatorio")
    @Column (unique = true, nullable = false)
    private String nombre;

    @NotBlank (message = "El campo apellido es obligatorio")
    @Column (unique = true, nullable = false)
    private String apellido;

    @NotBlank (message = "El campo cargo es obligatorio")
    @Column (unique = true, nullable = false)
    private String cargo;

}
