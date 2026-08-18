package herencia;

public class Animal {

    protected String nombre;
    protected int edad;
    protected String raza;

    public Animal(String nombre, int edad, String raza) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getRaza() {
        return this.raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    @Override
    public String toString() {
        return "Animal{" + "nombre=" + nombre + ", edad=" + edad + ", raza=" + raza + '}';
    }

    //METODOS

    protected void comer() {
        System.out.println(this.nombre + " esta comiendo");
    }

    protected void dormir() {
        System.out.println(this.nombre + " esta durmiendo");
    }
}
