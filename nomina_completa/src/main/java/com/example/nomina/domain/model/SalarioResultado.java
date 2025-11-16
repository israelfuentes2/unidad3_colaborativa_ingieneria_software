package com.example.nomina.domain.model;

public class SalarioResultado {
    private final double salarioBruto, descuentos, arl, fondoAhorro, bonoAlimentacion, bonoExtra, salarioNeto;

    public SalarioResultado(double sb,double d,double a,double f,double ba,double be,double sn){
        salarioBruto=sb; descuentos=d; arl=a; fondoAhorro=f; bonoAlimentacion=ba; bonoExtra=be; salarioNeto=sn;
    }

    public double getSalarioBruto(){ return salarioBruto; }
    public double getDescuentos(){ return descuentos; }
    public double getArl(){ return arl; }
    public double getFondoAhorro(){ return fondoAhorro; }
    public double getBonoAlimentacion(){ return bonoAlimentacion; }
    public double getBonoExtra(){ return bonoExtra; }
    public double getSalarioNeto(){ return salarioNeto; }

    @Override
    public String toString(){
        return "SalarioResultado{" +
        "salarioBruto=" + salarioBruto +
        ", descuentos=" + descuentos +
        ", arl=" + arl +
        ", fondoAhorro=" + fondoAhorro +
        ", bonoAlimentacion=" + bonoAlimentacion +
        ", bonoExtra=" + bonoExtra +
        ", salarioNeto=" + salarioNeto + "}";
    }
}
