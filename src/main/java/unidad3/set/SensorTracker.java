package unidad3.set;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.Collections;

public class SensorTracker {
    public static void main (String args[]){
        Set <String> camarasActivas = new HashSet <>();

        camarasActivas.add("CAM-O1");
        camarasActivas.add("CAM-O2");
        camarasActivas.add("CAM-O3");
        camarasActivas.add("CAM-O2");
        camarasActivas.add("CAM-O5");
        camarasActivas.add("CAM-O1");

        // Metodo para desactivar una camara
        camarasActivas.remove("CAM-O3");

        //Operaciones de conjuntos (Teoria de conjuntos aplicada a la IA)
        Set<String> camarasEnMantenimiento = new HashSet <>();
        camarasEnMantenimiento.add("CAM-O1");
        camarasEnMantenimiento.add("CAM-O5");

        //metodo RemoveAll(); diferencia de conjuntos
        // camaras activas  que no estan en mantenimiento

        System.out.println ("Camaras activas despues de remover " + " las camaras en mantenimiento " + camarasActivas);

        //Metodo clear para reiniciar la coleccion
        camarasActivas.clear();
    }
}
