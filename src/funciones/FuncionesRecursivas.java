package funciones;

public class FuncionesRecursivas {

    static int factorial(int numero){
        return numero <= 1 ? 1 : numero * factorial(numero - 1);
    }

    static void contador(int numero){
        if (numero == 1){
            IO.print(numero + " ");
        }else {
            contador(numero - 1);
            IO.print(numero + " ");
        }
    }

    public static void main(String[] args) {

        IO.println(factorial(4));

        contador(4);

      }

}
