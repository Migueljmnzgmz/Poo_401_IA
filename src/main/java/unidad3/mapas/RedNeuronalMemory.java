package unidad3.mapas;

import java.util.HashMap;
import java.util.Map;

public class RedNeuronalMemory {

    //Crear un mapa que reciba String y Double
    //
     //Agregar valores al mapa
    mapa.put("w1", 0.57);
    mapa.put("w2", 0.17);
    mapa.put("w4", 0.47);
    mapa.put("w5", 0.27);

    //Crear implementacion para sumar los pesos del mapa

    double sumPesos = 0.0;
    for (Double d : mapa.values()) {
        if(mapa.containsKey("w1")) {
            mapap.replace("w1", 0.87);
        }
        sumaPesos += d;
    }
    System.out.println("La suma total de los pesos del mapa es:: " + sumaPesos);

    //Metodo para remover de map
    mapa.remove("w2");

}
