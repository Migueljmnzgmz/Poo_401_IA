package unidad3.mapas;

import java.util.HashMap;
import java.util.Map;

public class ContadorTokenOptimizado {

    public static void main(String[] args) {

        //Arreglo de cadenas

        String [] tokens = {"ia", "neuronas", "ia", "python", "python", "modelos"};

        Map<String, Integer> frecuencias = new HashMap<>();

        for (String t: tokens){
            //Metodo de la interface map
            //Si t no existe pone 1
            //si t ya existe , suma el valor interior + el nuevo valor
            frecuencias.merge (t,1,
                    ( valorAnterior,  valorNuevo) -> valorAnterior+valorNuevo);
        }
        System.out.println("-----Frecuencias con el metodo Merge de Map");
        frecuencias.forEach((k, v)-> System.out.println(k + ":" + v))
    }
}
