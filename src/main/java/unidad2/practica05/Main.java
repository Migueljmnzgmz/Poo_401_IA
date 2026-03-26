package unidad2.practica05;

public class Main {
    public static void main(String[] args) {

        ProcesadorNLP p1 = new ProcesadorSimple();
        ProcesadorNLP p2 = new ProcesadorAnalisisSentimiento();

        String texto = "El dia es bueno, excelente y feliz";

        ProcesadorNLP[] lista = {p1, p2};

        for (int i = 0; i < lista.length; i++) {
            lista[i].cargarTexto(texto);

            lista[i].limpiarTexto();
            lista[i].tokenizar();

            Object resultado = lista[i].transformarParaModelo();

            System.out.println("Resultado: " + resultado);
        }
    }
}
