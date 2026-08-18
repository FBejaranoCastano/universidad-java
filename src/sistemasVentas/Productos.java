package sistemasVentas;

public class Productos {

    private final int idProducto;
    private String nombre;
    private double precio;
    private static int contadorProductos;

    public Productos(String nombre, double precio) {
        this.idProducto = ++Productos.contadorProductos;
        this.nombre = nombre;
        this.precio = precio;
    }

    public int getIdProducto() {
        return this.idProducto;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %-15s | Precio: $%.2f",
                this.idProducto, this.nombre, this.precio);
    }
}
