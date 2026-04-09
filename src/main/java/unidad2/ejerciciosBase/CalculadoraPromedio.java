package unidad2.ejerciciosBase;

import java.util.Scanner;

public class CalculadoraPromedio {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double nota1 = 0;
        double nota2 = 0;

        try {
            System.out.print("Ingresa la nota 1: ");
            nota1 = scanner.nextDouble();

            System.out.print("Ingresa la nota 2: ");
            nota2 = scanner.nextDouble();

            double promedio = (nota1 + nota2) / 2;
            System.out.println("El promedio es: " + promedio);

        } catch (Exception e) {
            System.out.println("Dato no aceptado");
        }

        scanner.close();
    }
}

