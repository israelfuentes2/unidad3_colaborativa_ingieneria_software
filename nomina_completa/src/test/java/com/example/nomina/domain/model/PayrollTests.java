package com.example.nomina.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class PayrollTests {

    @Test
    void testAsalariado(){
        var e = new EmpleadoAsalariado("1","Test", LocalDate.now().minusYears(6), 1_000_000);
        var r = e.calcularSalario();
        assertTrue(r.getBonoExtra()>0);
    }

    @Test
    void testHoras(){
        var e = new EmpleadoHoras("2","Horas", LocalDate.now().minusYears(2),10000,50);
        e.setAccesoFondoAhorro(true);
        var r = e.calcularSalario();
        assertEquals(550000, r.getSalarioBruto(), 0.001);
    }

    @Test
    void testComision(){
        var e = new EmpleadoComision("3","Comision", LocalDate.now().minusYears(3),1_000_000,30_000_000,0.05);
        var r = e.calcularSalario();
        assertTrue(r.getBonoExtra()>0);
    }
}
