package clases;

public class Persona {

    String nombre;
    int edad;
    double altura;

    public Persona(String nombre, int edad, double altura){
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
    }

    //Metodos
    void mostrarDatos(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura);
        IO.println("-------------------------------------");
    }

    public static void main(String[] args) {

        Persona persona = new Persona("Juan", 25, 1.75);
        persona.mostrarDatos();
        Persona persona2 = new Persona("Maria", 30, 1.60);
        persona2.mostrarDatos();
        Persona persona3 = new Persona("Pedro", 40, 1.80);
        persona3.mostrarDatos();

      }

}
