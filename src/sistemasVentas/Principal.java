package sistemasVentas;

public class Principal {

    public static void main(String[] args) {

        IO.println("***** Sistemas de Ventas *****");
        Productos producto1 = new Productos("Pantalòn", 55000);
        Productos producto2 = new Productos("Camisa", 35000);
        Productos producto3 = new Productos("Zapatos", 150000);

        IO.println(producto1);
        IO.println(producto2);
        IO.println(producto3);

        //! Primera Orden

        Orden orden1 = new Orden();
        Orden orden2 = new Orden();
        orden1.agregarProducto(producto1);
        orden1.agregarProducto(producto2);
        orden2.agregarProducto(producto3);
        orden2.agregarProducto(producto1);

        IO.println(orden1);
        IO.println(orden2);

    }

}
