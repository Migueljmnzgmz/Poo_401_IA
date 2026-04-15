package unidad2.practicaParadigma;

class Producto {
    String nombre;
    double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarDetalles() {
        System.out.println("Producto: " + nombre + " Precio: " + precio);
    }
}

class Electronica extends Producto {
    int garantia;

    public Electronica(String nombre, double precio, int garantia) {
        super(nombre, precio);
        this.garantia = garantia;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Electrónica: " + nombre + " Precio: " + precio + " Garantía: " + garantia + " meses");
    }
}

class Alimento extends Producto {
    String fechaDeCaducidad;

    public Alimento(String nombre, double precio, String fechaDeCaducidad) {
        super(nombre, precio);
        this.fechaDeCaducidad = fechaDeCaducidad;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Alimento: " + nombre + " Precio: " + precio + " Caduca: " + fechaDeCaducidad);
    }
}

class MainProductos {
    public static void main(String[] args) {
        Producto[] productos = new Producto[2];

        productos[0] = new Electronica("Laptop", 15000, 12);
        productos[1] = new Alimento("Pan", 30, "2026-05-01");

        for (Producto p : productos) {
            p.mostrarDetalles();
        }
    }
}
