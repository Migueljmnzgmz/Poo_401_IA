package unidad1.ClasificadoIA;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<ClasificadorIA> modelos = new ArrayList<>();

        modelos.add(new ArbolDeDecision());
        modelos.add(new SupportVectorMachine());
        modelos.add(new RedNeuronal());

        for (ClasificadorIA modelo : modelos) {
            modelo.predecir("Datos de prueba");
        }

    }
}

