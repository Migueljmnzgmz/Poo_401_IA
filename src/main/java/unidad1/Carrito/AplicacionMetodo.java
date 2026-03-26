package unidad1.Carrito;

public class AplicacionMetodo extends FuncionesVehiculo{


    @Override
    public String frenar() {
        return " Se esta frenando";
    }

    @Override
    public String acelerar() {
        return "Se esta acelerando";
    }

    public static void main (String[] args) {
        AplicacionMetodo frenar = new AplicacionMetodo();
        System.out.println(frenar.frenar());
        System.out.println(frenar.acelerar());
    }
}
