package herencia;

public class Perro extends Animal {

    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad, raza);
    }

    @Override
    protected void dormir() {
        IO.println(this.nombre + " Duermo ocho horas");
    }
}
