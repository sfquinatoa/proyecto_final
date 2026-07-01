package com.itsqmet.proyecto_final.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
@Table(name ="perfiles_empleado")
public class PerfilEmpleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "El campo biografia laboral es oblogatorio")
    @Column (unique = true, nullable = false)
    private String biografiaLaboral;

    @NotBlank(message = "El campo habilidades tecnicas es  obligatorias")
    @Column (unique = true, nullable = false)
    private String habilidadesTecnicas;

    @NotBlank(message = "El campo años de experiencia es obligatorias")
    private Integer anosExperiencia;


}
