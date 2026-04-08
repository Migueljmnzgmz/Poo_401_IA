package unidad2.interfaces.practica004;

class DataSet{

}

public class EjemploCargaMetodos {

    public void entrenar(DataSet[] datasets) {
        System.out.println("Metodo entrenar con 1 parametro");
    }

    public void entrenar(DataSet[] datasets, int epoca){
        System.out.println("Metodo entrenar sobrecargado con 2 parametros");
    }

}

