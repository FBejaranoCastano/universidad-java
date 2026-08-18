package argumentosVariables;

import java.util.Scanner;

public class ArgumentosVariables {

    public static void variosParametros(String[] nombres, int...numeros) {

        for (int i = 0; i < nombres.length; i++) {
            IO.println(nombres[i] + " " + numeros[i]);
        }

    }

    public static void main(String[] args) {

        variosParametros(new String[]{"Felipe","Alberto", "Jose"},  15,20,30);
      }

}
