package clases;

public class Aritmetica {

    private int operando1;
    private int operando2;

    public Aritmetica() {
    }

    public Aritmetica(int operando1, int operando2) {
        this.operando1 = operando1;
        this.operando2 = operando2;
    }

    public int sumar() {
        return operando1 + operando2;
    }

    public int restar() {
        return operando1 - operando2;
    }

    public int multiplicar() {
        return operando1 * operando2;
    }

    public int dividir() {
        if (operando2 == 0) {
            return 0;
        } else {
            return operando1 / operando2;
        }
    }

    public static void main(String[] args) {

        int operando1 = Integer.parseInt(IO.readln("Ingrese el primer operando: "));
        int operando2;

        do {
            operando2 = Integer.parseInt(IO.readln("Ingrese el segundo operando: "));
            if (operando2 == 0) {
                IO.println("El segundo operando no puede ser cero, ya que no se puede dividir por cero.");
            } else {
                break;
            }
        } while (true);

        Aritmetica aritmetica = new Aritmetica(operando1, operando2);
        IO.println(aritmetica.sumar());
        IO.println(aritmetica.restar());
        IO.println(aritmetica.multiplicar());
        IO.println(aritmetica.dividir());
        IO.println("Aritmetica sin parametros:");
        Aritmetica aritmetica2 = new Aritmetica();
        IO.println(aritmetica2.sumar());
        IO.println(aritmetica2.restar());
        IO.println(aritmetica2.multiplicar());
        IO.println(aritmetica2.dividir());


    }
}
