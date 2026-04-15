package unidad2.practicaParadigma;
import java.util.ArrayList;

public class Estudiante {
    String nombre;
    int id;

    public Estudiante(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
    }
}

class Clase {
    String nombreDeClase;
    ArrayList<Estudiante> estudiantes;

    public Clase(String nombreDeClase) {
        this.nombreDeClase = nombreDeClase;
        estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public void mostrarEstudiantes() {
        System.out.println("Estudiantes en " + nombreDeClase + ":");
        for (Estudiante e : estudiantes) {
            System.out.println(e.nombre);
        }
    }

    public static void main(String[] args) {
        Clase clase = new Clase("Programación");

        Estudiante e1 = new Estudiante("Juan", 1);
        Estudiante e2 = new Estudiante("Ana", 2);
        Estudiante e3 = new Estudiante("Luis", 3);

        clase.agregarEstudiante(e1);
        clase.agregarEstudiante(e2);
        clase.agregarEstudiante(e3);

        clase.mostrarEstudiantes();
    }
}
