package funciones;

public class EsPar {

    static boolean esPar(int numero){
       return numero % 2 == 0;
    }

    public static void main(String[] args) {

        String esPar = esPar(11) ? "Es par" : "Es impar";
        IO.println(esPar);

    }
}
