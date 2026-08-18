package herencia;

public class AnimalPrincipal {

    public static void main(String[] args) {

        Animal perro = new Perro("Firulais", 3, "Labrador");
        Animal perro2 = new Perro("Rex", 2, "Pitbull");

        perro.comer();
        perro.dormir();
        perro2.comer();
        perro2.dormir();

    }

}
