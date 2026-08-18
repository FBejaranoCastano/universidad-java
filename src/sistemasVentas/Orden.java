package sistemasVentas;

public class Orden {

    private final int idOrden;
    private Productos productos[];
    private int contadorProductos;
    private static final int MAX_PRODUCTO = 10;
    private static int contadorOrdenes;

    public Orden() {
        this.idOrden = ++Orden.contadorOrdenes;
        this.productos = new Productos[MAX_PRODUCTO];
    }

    public void agregarProducto(Productos producto) {

        if (contadorOrdenes < MAX_PRODUCTO) this.productos[this.contadorProductos++] = producto;
        else System.out.println("Se ha superado el màximo de productos: " + Orden.MAX_PRODUCTO);

    }

    public double calcularTotal() {

        double total = 0;

        for (int i = 0; i < this.contadorProductos; i++) {

            Productos producto = this.productos[i];
            total += producto.getPrecio();

        }

        return total;

    }

    /*public void mostrarOrden() {
        IO.println("Orden: " + this.idOrden);
        IO.println("\tTotal de la orden: $" + this.calcularTotal());
        IO.println("\tProductos de la orden: ");
        for (int i = 0; i < this.contadorProductos; i++) {

            IO.println("\t\t" + this.productos[i]);
        }
    }*/

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Orden: ").append(this.idOrden).append("\n");
        sb.append("\tTotal de la orden: $").append(this.calcularTotal()).append("\n");
        sb.append("\tProductos de la orden: \n");

        for (int i = 0; i < this.contadorProductos; i++) {
            sb.append("\t\t").append(this.productos[i]).append("\n");
        }

        return sb.toString();
    }
}
