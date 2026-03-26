package unidad1.Metricaa;

public class Metrica {

    protected double[] valoresReales;
    protected double[] valoresPredichos;

    public Metrica(double[] reales, double[] predichos) {
        valoresReales = reales;
        valoresPredichos = predichos;
    }

    public double calcularResultado() {
        return 0;
    }
}