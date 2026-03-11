package unidad1.Metricaa;

public class Precision extends Metrica {

    public Precision(List<Double> reales, List<Double> predichos) {
        super(reales, predichos);
    }

    @Override
    public double calcularResultado() {
        return correctos / total;
    }
}
