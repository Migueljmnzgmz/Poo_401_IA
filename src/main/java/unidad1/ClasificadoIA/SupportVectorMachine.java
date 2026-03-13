package unidad1.ClasificadoIA;

public class SupportVectorMachine extends ClasificadorIA{

    public SupportVectorMachine() {
        super("Support Vector Machine");
    }
    @Override
    public void predecir(String datosEntrada) {
        System.out.println (nombreModelo + "Prediciendo datos");
    }
}
