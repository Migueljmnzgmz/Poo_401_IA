package unidad1.Examen1P;

public class TarjetaCredito extends MetodoPago {

    public TarjetaCredito(double monto) {
        super(monto);
    }


    @Override
    public void procesarPago() {
        System.out.println("Pon tus 16 digitos + los 3 numeros de atras:");
        System.out.println("Pago" + monto);
    }
}
