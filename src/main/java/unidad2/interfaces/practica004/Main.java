package unidad2.interfaces.practica004;

public class Main {

    public static void main (String[] args) {

        EjemploCargaMetodos carga = new EjemploCargaMetodos();

        DataSet[] datasets = new DataSet[5];
        int epoca = 1;

        carga.entrenar(datasets, epoca);
        carga.entrenar(datasets);
    }
}
