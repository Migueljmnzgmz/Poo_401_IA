package unidad1.ClasificadoIA;

public class RedNeuronal extends ClasificadorIA {

    public RedNeuronal() {
        super("Red Neuronal");
    }
    @Override
    public void predecir(String datosEntrada) {
        System.out.println (nombreModelo + "Prediciendo datos");
    }
}
