package unidad3.listas;

public class MetricaEntrenamiento {

    int epoca;
    double loss;
    double accuracy;

    public MetricaEntrenamiento(int epoca, double loss, double accuracy) {
        this.epoca = epoca;
        this.loss = loss;
        this.accuracy = accuracy;
    }

    @Override
    public String toString() {
        return "MetricaEntrenamiento{" +
                "epoca= " + epoca +
                ", loss= " + loss +
                ", accuracy= " + accuracy +
                "}";
    }
}
