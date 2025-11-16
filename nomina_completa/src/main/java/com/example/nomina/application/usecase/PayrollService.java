package com.example.nomina.application.usecase;

import com.example.nomina.domain.model.Empleado;
import com.example.nomina.domain.model.SalarioResultado;
import com.example.nomina.domain.ports.repository.EmpleadoRepository;
import java.util.List;
import java.util.Optional;

public class PayrollService {
    private final EmpleadoRepository repo;

    public PayrollService(EmpleadoRepository repo){ this.repo=repo; }

    public void addEmpleado(Empleado e){ repo.save(e); }

    public Optional<SalarioResultado> calcularNomina(String id){
        return repo.findById(id).map(Empleado::calcularSalario);
    }

    public List<Empleado> listar(){ return repo.findAll(); }

    public void eliminar(String id){ repo.delete(id); }
}
