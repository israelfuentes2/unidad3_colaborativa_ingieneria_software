package com.example.nomina.domain.model;

import java.time.LocalDate;

public class EmpleadoHoras extends Empleado {
    private final double tarifaHora;
    private final double horasTrabajadas;
    private boolean accesoFondoAhorro;

    public EmpleadoHoras(String id,String n,LocalDate fi,double tarifa,double horas){
        super(id,n,fi);
        if(horas<0) throw new IllegalArgumentException("Horas no pueden ser negativas");
        tarifaHora=tarifa; horasTrabajadas=horas;
    }

    public void setAccesoFondoAhorro(boolean v){ accesoFondoAhorro=v; }

    @Override
    public SalarioResultado calcularSalario(){
        double horasNormales = Math.min(40, horasTrabajadas);
        double extras = Math.max(0, horasTrabajadas - 40);
        double sb = horasNormales*tarifaHora + extras*tarifaHora*1.5;

        double d = sb*DEDUCCION_OBLIGATORIA;
        double arl = sb*ARL_RATE;

        double fondo = 0;
        if(añosEnEmpresa()>=1 && accesoFondoAhorro) fondo = sb*0.02;

        double sn = sb - d - arl - fondo;
        if(sn<0) sn=0;

        return new SalarioResultado(sb,d,arl,fondo,0,0,sn);
    }
}
