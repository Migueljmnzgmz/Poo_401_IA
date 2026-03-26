package unidad1.Examen1P;

public abstract class MetodoPago {

    protected double monto;

    public MetodoPago(double monto) {
        this.monto = monto;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public abstract void procesarPago();  //Abstraccion
}