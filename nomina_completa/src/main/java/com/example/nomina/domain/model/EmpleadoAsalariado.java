package com.example.nomina.domain.model;

import java.time.LocalDate;

public class EmpleadoAsalariado extends Empleado {
    private final double salarioMensual;

    public EmpleadoAsalariado(String id,String nombre,LocalDate fi,double salarioMensual){
        super(id,nombre,fi);
        this.salarioMensual=salarioMensual;
    }

    @Override
    public SalarioResultado calcularSalario(){
        double sb = salarioMensual;
        double bonoExtra = (añosEnEmpresa()>5 ? sb*0.10 : 0);
        double bonoAlimentacion = 1_000_000;
        double d = sb*DEDUCCION_OBLIGATORIA;
        double arl = sb*ARL_RATE;

        double sn = sb+bonoExtra+bonoAlimentacion-d-arl;
        if(sn<0) sn=0;

        return new SalarioResultado(sb,d,arl,0,bonoAlimentacion,bonoExtra,sn);
    }
}
