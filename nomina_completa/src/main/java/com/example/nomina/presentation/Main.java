package com.example.nomina.presentation;

import com.example.nomina.application.usecase.PayrollService;
import com.example.nomina.domain.model.*;
import com.example.nomina.infra.repository.InMemoryEmpleadoRepository;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        var repo = new InMemoryEmpleadoRepository();
        var service = new PayrollService(repo);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- SISTEMA DE NÓMINA ---");
            System.out.println("1. Listar empleados");
            System.out.println("2. Calcular salario");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            String opcion = sc.nextLine();

            switch (opcion) {

                case "1" -> {
                    System.out.println("\n--- LISTA DE EMPLEADOS ---");
                    service.listar().forEach(e ->
                            System.out.println(e.getId() + " - " + e.getNombre() + " - " + e.getClass().getSimpleName())
                    );
                }

                case "2" -> {
                    System.out.print("ID del empleado: ");
                    String id = sc.nextLine();
                    var resultado = service.calcularNomina(id);

                    if (resultado.isPresent()) {
                        System.out.println("\n--- RESULTADO DEL CÁLCULO ---");
                        System.out.println(resultado.get());
                    } else {
                        System.out.println("❌ Empleado no encontrado.");
                    }
                }

                case "0" -> {
                    System.out.println("Saliendo del sistema...");
                    return;
                }

                default -> System.out.println("❌ Opción inválida, intenta de nuevo.");
            }
        }
    }
}
