package unidad2.practica05;

abstract class ProcesadorNLP {
    protected String textoCrudo;

    public void cargarTexto(){};
    public  abstract List <String> tokenizar;
    public void limpiarTexto (){};
    public abstract Object tranformarModelo();
