package unidad1.dronechallenge;

public class mainDrone {

    public static void main(String[] args) {

        Drone drone1 = new Drone("Drone-01", 100);
        Drone drone2 = new Drone("Drone-02", 100);
        Drone drone3 = new Drone("Drone-03", 100);

        drone1.mostrarEstado();
        drone2.mostrarEstado();
        drone3.mostrarEstado();

        drone1.setBatteryLevel(50);

        System.out.println("\nDespues del cambio:");

        drone1.mostrarEstado();
        drone2.mostrarEstado();
        drone3.mostrarEstado();
    }
}