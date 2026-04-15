package unidad2.practicaParadigma;

public class Calculadora {

    public int sumar(int a, int b) {
        return a + b;
    }

    public int sumar(int a, int b, int c) {
        return a + b + c;
    }

    public double sumar(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("Suma 2 enteros: " + calc.sumar(3, 5));
        System.out.println("Suma 3 enteros: " + calc.sumar(1, 2, 3));
        System.out.println("Suma 2 decimales: " + calc.sumar(2.5, 3.7));
    }
}
