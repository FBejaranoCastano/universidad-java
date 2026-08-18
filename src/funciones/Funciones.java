package funciones;

public class Funciones {

    static double sumar(double ...numeros){
        double suma = 0;
        for (double n : numeros) {
            suma += n;
        }
        return suma;
    }

    public static void main(String[] args) {

        IO.println(sumar(1,2,3,4,5,6,7,8,9));
        IO.println(sumar(10,20,30,40,50,60,70,80,90,100));

      }

}
