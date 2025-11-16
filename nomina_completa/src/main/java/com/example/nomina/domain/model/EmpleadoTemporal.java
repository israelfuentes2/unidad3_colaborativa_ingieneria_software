package com.example.nomina.domain.model;

import java.time.LocalDate;

public class EmpleadoTemporal extends Empleado {
    private final double salarioMensual;
    private final LocalDate fin;

    public EmpleadoTemporal(String id,String n,LocalDate fi,LocalDate fin,double s){
        super(id,n,fi);
        this.salarioMensual=s; this.fin=fin;
    }

    @Override
    public SalarioResultado calcularSalario(){
        double sb = salarioMensual;
        double d = sb*DEDUCCION_OBLIGATORIA;
        double arl = sb*ARL_RATE;
        double sn = sb-d-arl;
        if(sn<0) sn=0;
        return new SalarioResultado(sb,d,arl,0,0,0,sn);
    }
}
