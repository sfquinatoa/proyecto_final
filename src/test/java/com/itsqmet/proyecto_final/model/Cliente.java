package com.itsqmet.proyecto_final.model;
 import jakarta.persistence.*;
 import jakarta.validation.constraints.NotBlank;
 import jakarta.validation.constraints.Size;
 import lombok.Data;

@Data
@Entity
@Table(name = "clientes")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank (message = "El nombre es obligatorio")
    @Column (unique = true, nullable = false)
    private String nombreEmpresa;

    @NotBlank (message = "El ruc es obligatorio")
    @Size(min= 10)
    private String ruc;

    @NotBlank (message = "El Contacto de correo es obligatorio")
    @Column (unique = true, nullable = false)
    private String correoContacto;

}
