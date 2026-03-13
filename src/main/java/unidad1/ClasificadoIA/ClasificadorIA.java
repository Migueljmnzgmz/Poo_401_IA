package unidad1.ClasificadoIA;

public abstract class ClasificadorIA {

    protected String nombreModelo;

    public ClasificadorIA(String nombreModelo) {
        this.nombreModelo = nombreModelo;
    }

    public abstract void predecir(String datosEntrada);
}
