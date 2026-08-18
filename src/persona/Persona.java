package persona;

public class Persona {

    String nombre;
    private int edad;
    private double altura;
    private static int contadorPersonas;

    public Persona(String nombre, int edad, double altura) {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
        contadorPersonas++;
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

    public double getAltura() {
        return this.altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    //Metodos
    void mostrarDatos() {
        IO.println("ID: " + contadorPersonas);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad);
        System.out.println("Altura: " + this.altura);
        IO.println("-------------------------------------");
    }

}
