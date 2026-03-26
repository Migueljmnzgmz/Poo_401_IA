package unidad1.Examen1P;

public class PayPal extends MetodoPago {

    public PayPal(double monto) {
        super(monto);
    }

    @Override
    public void procesarPago() {
        System.out.println("Confirma tu corrreo de PayPal");
        System.out.println("Pago: " + monto);
    }
}
