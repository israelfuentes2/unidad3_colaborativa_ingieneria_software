package com.example.nomina.domain.model;

import java.time.LocalDate;

public class EmpleadoComision extends Empleado {
    private final double salarioBase;
    private final double ventasMes;
    private final double porcentaje;

    public EmpleadoComision(String id,String n,LocalDate fi,double base,double ventas,double p){
        super(id,n,fi);
        if(ventas<0) throw new IllegalArgumentException("Ventas no pueden ser negativas");
        salarioBase=base; ventasMes=ventas; porcentaje=p;
    }

    @Override
    public SalarioResultado calcularSalario(){
        double comision = ventasMes*porcentaje;
        double sb = salarioBase + comision;

        double bonoExtra = (ventasMes>20_000_000 ? ventasMes*0.03 : 0);
        double bonoAlimentacion = 1_000_000;

        double d = sb*DEDUCCION_OBLIGATORIA;
        double arl = sb*ARL_RATE;

        double sn = sb+bonoExtra+bonoAlimentacion-d-arl;
        if(sn<0) sn=0;

        return new SalarioResultado(sb,d,arl,0,bonoAlimentacion,bonoExtra,sn);
    }
}
