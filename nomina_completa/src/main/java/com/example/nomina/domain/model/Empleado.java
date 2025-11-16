package com.example.nomina.domain.model;

import java.time.LocalDate;
import java.time.Period;

public abstract class Empleado {
    protected String id;
    protected String nombre;
    protected LocalDate fechaIngreso;

    public static final double ARL_RATE = 0.005;
    public static final double DEDUCCION_OBLIGATORIA = 0.04;

    public Empleado(String id, String nombre, LocalDate fechaIngreso) {
        this.id = id;
        this.nombre = nombre;
        this.fechaIngreso = fechaIngreso;
    }

    public int añosEnEmpresa() {
        return Period.between(fechaIngreso, LocalDate.now()).getYears();
    }

    public abstract SalarioResultado calcularSalario();

    public String getId(){ return id; }
    public String getNombre(){ return nombre; }
    public LocalDate getFechaIngreso(){ return fechaIngreso; }
}
