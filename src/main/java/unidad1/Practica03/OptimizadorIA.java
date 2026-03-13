package unidad1.Practica03;

public class OptimizadorIA {
    public abstract class OptimizadorIA {

        protected String nombreAlgoritmo;

        public OptimizadorIA(String nombreAlgoritmo) {
            this.nombreAlgoritmo = nombreAlgoritmo;
        }

        public abstract void ajustarParametros();
    }
}
