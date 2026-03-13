package unidad1.ClasificadoIA;

public class ArbolDeDecision extends ClasificadorIA {


    public ArbolDeDecision() {
        super("Arbol de Decision");
    }

    @Override
    public void predecir(String datosEntrada) {
        System.out.println (nombreModelo + "Prediciendo datos");
    }
}
