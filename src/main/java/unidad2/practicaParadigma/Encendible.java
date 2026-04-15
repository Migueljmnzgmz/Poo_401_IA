package unidad2.practicaParadigma;

public interface Encendible {
    void encender();
    void apagar();
}

class TV implements Encendible {

    @Override
    public void encender() {
        System.out.println("La TV está encendida.");
    }

    @Override
    public void apagar() {
        System.out.println("La TV está apagada.");
    }
}

class Bombilla implements Encendible {

    @Override
    public void encender() {
        System.out.println("La bombilla está encendida.");
    }

    @Override
    public void apagar() {
        System.out.println("La bombilla está apagada.");
    }
}

class MainDispositivos {
    public static void main(String[] args) {
        Encendible[] dispositivos = new Encendible[2];

        dispositivos[0] = new TV();
        dispositivos[1] = new Bombilla();

        for (Encendible d : dispositivos) {
            d.encender();
            d.apagar();
        }
    }
}
