package persona;

public class PrincipalPersona {

    public static void main(String[] args) {

        Persona persona = new Persona("Juan", 25, 1.75);
        persona.mostrarDatos();
        Persona persona2 = new Persona("Maria", 30, 1.60);
        persona2.mostrarDatos();
        Persona persona3 = new Persona("Pedro", 40, 1.80);
        persona3.mostrarDatos();
        Persona persona4 = new Persona("Maria", 40, 1.80);
        persona4.mostrarDatos();

    }

}
