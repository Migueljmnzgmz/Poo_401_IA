package unidad1.dronechallenge;

public class Drone {

    private String id;
    private int batteryLevel;

    //constructor
    public Drone(String id, int batteryLevel) {
        this.id = id;
        this.batteryLevel = batteryLevel;
    }

    //cambiar la bateria
    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    //mostrar estado del drone
    public void mostrarEstado() {
        System.out.println("Drone ID: " + id + " | Bateria: " + batteryLevel + "%");
    }
}