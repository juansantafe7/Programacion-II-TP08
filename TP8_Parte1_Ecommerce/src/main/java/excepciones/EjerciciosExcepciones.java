/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package excepciones;

import java.io.*;
import java.util.Scanner;

public class EjerciciosExcepciones {


    public static void divisionSegura(Scanner sc) {
        System.out.println("== División segura ==");
        try {
            System.out.print("Ingresá el dividendo: ");
            double a = leerDouble(sc);
            System.out.print("Ingresá el divisor: ");
            double b = leerDouble(sc);

            if (b == 0.0) {
                throw new ArithmeticException("No se puede dividir por cero");
            }
            double r = a / b;
            System.out.println("Resultado: " + r);
        } catch (ArithmeticException ex) {
            System.out.println("Error aritmético: " + ex.getMessage());
        }
    }


    public static void conversionEntero(Scanner sc) {
        System.out.println("== Conversión de cadena a número ==");
        System.out.print("Ingresá un número entero: ");
        String texto = sc.nextLine();
        try {
            int n = Integer.parseInt(texto.trim());
            System.out.println("Entero válido: " + n);
        } catch (NumberFormatException ex) {
            System.out.println("Número inválido: \"" + texto + "\"");
        }
    }

    public static void lecturaArchivo(Scanner sc) {
        System.out.println("== Lectura de archivo (con finally) ==");
        System.out.print("Ruta del archivo a leer (ej: datos.txt): ");
        String ruta = sc.nextLine();

        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(ruta));
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + ruta);
        } catch (IOException e) {
            System.out.println("Error de I/O: " + e.getMessage());
        } finally {
            if (br != null) {
                try { br.close(); } catch (IOException ignored) {}
            }
        }
    }


    public static void validarEdad(Scanner sc) {
        System.out.println("== Validación de edad (excepción personalizada) ==");
        System.out.print("Ingresá una edad: ");
        String entrada = sc.nextLine();
        try {
            int edad = Integer.parseInt(entrada.trim());
            chequearEdad(edad);
            System.out.println("Edad válida: " + edad);
        } catch (NumberFormatException e) {
            System.out.println("Debés ingresar un número entero.");
        } catch (EdadInvalidaException e) {
            System.out.println("Edad inválida: " + e.getMessage());
        }
    }

    private static void chequearEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Fuera de rango (0–120): " + edad);
        }
    }


    public static void lecturaArchivoTWR(Scanner sc) {
        System.out.println("== Lectura de archivo (try-with-resources) ==");
        System.out.print("Ruta del archivo a leer (ej: datos.txt): ");
        String ruta = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String l;
            while ((l = br.readLine()) != null) {
                System.out.println(l);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + ruta);
        } catch (IOException e) {
            System.out.println("Error de I/O: " + e.getMessage());
        }
    }


    private static double leerDouble(Scanner sc) {
        while (true) {
            String s = sc.nextLine();
            try {
                return Double.parseDouble(s.trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Reintentá: ");
            }
        }
    }
}