package unidad1.ElOrquestador;

public class Main {

    public static void main(String[] args) {

        ProcesadorDeAudio p1 = new ReductorDeEco();
        ProcesadorDeAudio p2 = new Ecualizador();
        ProcesadorDeAudio p3 = new Normalizador();

        p1.filtrar();
        p2.filtrar();
        p3.filtrar();

    }
}
