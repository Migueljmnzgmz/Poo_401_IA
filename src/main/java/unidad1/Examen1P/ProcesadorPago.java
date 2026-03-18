package unidad1.Examen1P;

public class ProcesadorPago {

    public void procesarTodos(MetodoPago[] pagos) {

        for (MetodoPago p : pagos) {  //Poliformismo
            p.procesarPago();
        }
    }
}