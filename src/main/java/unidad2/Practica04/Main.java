package unidad2.Practica04;

public class Main {
    public static void main(String[] args) {

        SensorIA[] percepcionHub = new SensorIA[3];

        percepcionHub[0] = new SensorLidar("LidarX", 15.5);
        percepcionHub[1] = new SensorVision("VisionPro", 10.2);
        percepcionHub[2] = new SensorUltrasonido("UltraSonic", 5.8);

        for (int i = 0; i < percepcionHub.length; i++) {
            percepcionHub[i].leerDatos();
        }
    }
}