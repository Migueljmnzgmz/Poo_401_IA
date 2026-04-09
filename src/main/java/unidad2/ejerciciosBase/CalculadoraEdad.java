package unidad2.ejerciciosBase;

import java.util.Scanner;

public class CalculadoraEdad {
    public static void main(String [] args){
        int anioActual = 2026;

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Ingresa tu anio de nacimiento:");
            int anioNacimiento = nextInt();
        } catch (Exception e) {
            System.out.println("Error al ingresar el tipo de dato" + e.getMessage());
        }  finally {
            sc.close();
        }



    }
}
