package unidad1.act27feb;

public class SistemasNLP {
    /**
     * PRACTICA: ABSTRACCIÓN Y ENCAPSULAMIENTO EN IA
     * Alumno:
     * Materia: POO - Ingeniería en IA
     */

// 1. LA ABSTRACCIÓN: El contrato general
    abstract class MotorIA {

        // Atributos encapsulados (protegidos)
        private String nombreModelo;
        private double precision;

        public MotorIA(String nombre, double precision) {
            this.nombreModelo = nombre;
            setPrecision(precision); //se usa el setter para asignar preciosion y hacer que pase la validacion y no se asigne directamente
        }

        // Getter para nombre
        public String getNombre() {
            return nombreModelo;
        }

        public double getPrecision() { //se agrega el getter para la precision
            return precision;
        }

        public void setPrecision(double precision) { //se usa setter para validar la precision entre 0 y 1.0
            if (precision >= 0.0 && precision <= 1.0) {
                this.precision = precision;
            } else {
                System.out.println("Error: La precision debe estar entre 0.0 y 1.0");
            }
        }

        public abstract void analizar(String texto); // aqui se obliga a las clases hijas a implementarla
    }


    // 2. LA IMPLEMENTACIÓN: Detalle complejo oculto
    class AnalizadorSentimientos extends MotorIA {

        public AnalizadorSentimientos() {
            super("Sentiment-BERT-Lite", 0.89);
        }

        @Override
        public void analizar(String texto) {
            System.out.println("\n--- Ejecutando Modelo: " + getNombre() + " ---");
            System.out.println("Precision del modelo: " + getPrecision());

            // Simulacion de proceso interno
            System.out.println("[INFO] Tokenizando texto...");
            System.out.println("[INFO] Extrayendo embeddings semanticos...");

            // Logica simple para clasificacion
            if (texto.toLowerCase().contains("feliz") ||
                    texto.toLowerCase().contains("bueno")) {

                double score = Math.random();
                System.out.println("RESULTADO: Sentimiento Positivo (Score: " + score + ")");
            } else {
                System.out.println("RESULTADO: Sentimiento Negativo o Neutro.");
            }
        }
    }

    // 3. EL USO: Interfaz simplificada
    public class Main {
        public static void main(String[] args) {
            // TODO: Instanciar un objeto de tipo AnalizadorSentimientos usando la referencia de la clase abstracta.
            // Ejemplo: MotorIA miModelo = new ...

            System.out.println("Sistema de IA Iniciado...");

            // TODO: Llamar al método analizar con los siguientes textos:
            // 1. "Hoy es un día muy bueno y estoy feliz"
            // 2. "El servicio fue terrible"

        /* REFLEXIÓN PARA EL ALUMNO:
           ¿Puedes cambiar la precisión del modelo directamente con miModelo.precision = 5.0?
           ¿Por qué es importante que el método analizar() oculte los pasos de tokenización?
        */
        }
    }

