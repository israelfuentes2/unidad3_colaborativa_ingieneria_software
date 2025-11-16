package com.example.nomina.domain.ports.repository;

import com.example.nomina.domain.model.Empleado;
import java.util.List;
import java.util.Optional;

public interface EmpleadoRepository {
    void save(Empleado e);
    Optional<Empleado> findById(String id);
    List<Empleado> findAll();
    void delete(String id);
}
