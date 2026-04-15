package unidad2.herenciaySobreEscritura;

abstract class FiguraGeometrica {

    protected String nombre;

    public FiguraGeometrica(String nombre){
        this.nombre = nombre;
    };

    abstract double calcularArea();

    public void mostrarNombre(){
        System.out.println("Nombre: " + nombre);

    }
}
