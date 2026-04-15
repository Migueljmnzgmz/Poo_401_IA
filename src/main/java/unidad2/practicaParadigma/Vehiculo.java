package unidad2.practicaParadigma;

public class Vehiculo {
    int velocidad;
    int numLlantas;

    public Vehiculo(int velocidad, int numLlantas) {
        this.velocidad = velocidad;
        this.numLlantas = numLlantas;
    }

    public void acelerar() {
        velocidad += 5;
        System.out.println("Velocidad: " + velocidad);
    }
}

class Bicicleta extends Vehiculo {

    public Bicicleta() {
        super(0, 2);
    }

    @Override
    public void acelerar() {
        velocidad += 5;
        System.out.println("Bicicleta acelerando. Velocidad: " + velocidad);
    }
}

class Automovil extends Vehiculo {

    public Automovil() {
        super(0, 4);
    }

    @Override
    public void acelerar() {
        velocidad += 20;
        System.out.println("Automóvil acelerando más rápido. Velocidad: " + velocidad);
    }
}

class MainVehiculos {
    public static void main(String[] args) {
        Bicicleta bici = new Bicicleta();
        Automovil auto = new Automovil();

        bici.acelerar();
        auto.acelerar();
    }
}