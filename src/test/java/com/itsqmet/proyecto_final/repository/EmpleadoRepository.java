package com.itsqmet.proyecto_final.repository;

import com.itsqmet.proyecto_final.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpleadoRepository  extends JpaRepository<Empleado, Long> {
}
