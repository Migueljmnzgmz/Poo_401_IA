package unidad2.interfaces;

interface Serializable{
    public void a();

}


interface Tokenizable{
    public void b();

}


public interface Entrenable {
    public void c();
}

class modelo implements Serializable, Tokenizable, Entrenable {
    @Override
    public void a() {

    }
    @Override
    public void b() {

    }
    @Override
    public void c() {}
}