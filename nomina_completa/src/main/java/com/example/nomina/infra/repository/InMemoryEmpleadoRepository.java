package com.example.nomina.infra.repository;

import com.example.nomina.domain.model.Empleado;
import com.example.nomina.domain.ports.repository.EmpleadoRepository;

import java.util.*;

public class InMemoryEmpleadoRepository implements EmpleadoRepository {

    private final Map<String,Empleado> store = new HashMap<>();

    @Override
    public void save(Empleado e){ store.put(e.getId(), e); }

    @Override
    public Optional<Empleado> findById(String id){ return Optional.ofNullable(store.get(id)); }

    @Override
    public List<Empleado> findAll(){ return new ArrayList<>(store.values()); }

    @Override
    public void delete(String id){ store.remove(id); }
}
