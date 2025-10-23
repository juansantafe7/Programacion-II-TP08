/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tp8.app;

import excepciones.EjerciciosExcepciones;
import java.util.Scanner;

public class MainParte2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;
        do {
            System.out.println("\n=== TP8 – Parte 2: Excepciones ===");
            System.out.println("1) División segura (ArithmeticException)");
            System.out.println("2) Conversión a entero (NumberFormatException)");
            System.out.println("3) Lectura de archivo (FileNotFoundException + finally)");
            System.out.println("4) Edad inválida (Excepción personalizada)");
            System.out.println("5) Lectura con try-with-resources (IOException)");
            System.out.println("0) Salir");
            System.out.print("Elegí opción: ");

            String entrada = sc.nextLine();
            if (entrada.isBlank()) entrada = "-1";
            try { op = Integer.parseInt(entrada); } catch (NumberFormatException e) { op = -1; }

            switch (op) {
                case 1 -> EjerciciosExcepciones.divisionSegura(sc);
                case 2 -> EjerciciosExcepciones.conversionEntero(sc);
                case 3 -> EjerciciosExcepciones.lecturaArchivo(sc);
                case 4 -> EjerciciosExcepciones.validarEdad(sc);
                case 5 -> EjerciciosExcepciones.lecturaArchivoTWR(sc);
                case 0 -> System.out.println("Fin Parte 2.");
                default -> System.out.println("Opción inválida.");
            }
        } while (op != 0);

        sc.close();
    }
}