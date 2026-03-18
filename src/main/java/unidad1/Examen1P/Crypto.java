package unidad1.Examen1P;

public class Crypto extends MetodoPago {

    public Crypto(double monto) {
        super(monto);
    }

    @Override
    public void procesarPago() {
        System.out.println("Elige tu cryptomoneda campeon");
        System.out.println("Pago: " + monto);
    }
}
