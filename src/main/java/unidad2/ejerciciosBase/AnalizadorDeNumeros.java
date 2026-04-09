package unidad2.ejerciciosBase;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AnalizadorDeNumeros {

    public static void main(String[] args ) {
        //tarea
        int suma = 0;
        for (int i = 0; i <100; i++) {
            suma += i;
        }
        System.out.println("La suma es: " + " " + suma);

        // subtarea

        List<Integer> numeros = new ArrayList<>();
        numeros.add(1);
        numeros.add(2);
        numeros.add(3);

        for (Integer d : numeros)  {
            System.out.println("Valor " + d);
        }

        // Tarea 2

        int num = 1;

        while (num <51){
            if (num =51){
                System.out.println ("Numero encontrado" + "" + num);
                break;
            }
            num++;
        }

        //Tarea 3

        Scanner sc = new Scanner(System.in);
        String pass = "qwerty1230;";
        boolean esIncorrecta=false;
        do{
            System.out.println("Ingresa una contrasella");
            String entrada = sc.nextLine();
            esIncorrecta = !entrada.equals(pass);
        } while(esIncorrecta);

        System.out.println("Contrasella Aceptada")

    }
}
