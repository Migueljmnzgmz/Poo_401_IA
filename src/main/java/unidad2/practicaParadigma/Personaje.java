package unidad2.practicaParadigma;

abstract class Personaje {
    abstract void atacar();
}

class Guerrero extends Personaje {
    @Override
    void atacar() {
        System.out.println("El guerrero ataca con una espada.");
    }
}

class Mago extends Personaje {
    @Override
    void atacar() {
        System.out.println("El mago lanza un hechizo.");
    }
}

class MainJuego {
    public static void main(String[] args) {
        Guerrero g = new Guerrero();
        Mago m = new Mago();

        g.atacar();
        m.atacar();

        // Personaje p = new Personaje(); ❌ No permitido (abstracta)
    }
}
