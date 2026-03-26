package unidad1.LaCompetencia;

public class Main {

    public static void main(String[] args) {

        EvaluadorMetricas evaluador1 = new ErrorCuadraticoMedio();
        EvaluadorMetricas evaluador2 = new ErrorAbsolutoMedio();

        evaluador1.calcularError();
        evaluador2.calcularError();
    }
}
