package matrices;

public class sumaDiagonal {

    public static void main(String[] args) {

        int filas, columnas, sumaDiagonal = 0;
        int[][] matriz;

        do {
            filas = Integer.parseInt(IO.readln("Ingresa la cantidad de filas: "));
            columnas = Integer.parseInt(IO.readln("Ingresa la cantidad de columnas: "));
            if (filas != columnas) {
                IO.println("Las filas y columnas deben ser iguales.");
            } else {
                break;
            }
        }while (true);

        matriz = new int[filas][columnas];
        IO.println("Ingresa los valores de la matriz:");

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = Integer.parseInt(IO.readln("Valor [" + i + "]" + "[" + j + "]: "));
            }
        }

        // Imprimir la matriz como una tabla
        IO.println("\n--- Matriz Resultante ---");
        for (int i = 0; i < matriz.length; i++) {
            IO.print("| "); // Borde izquierdo de la fila
            for (int j = 0; j < matriz[i].length; j++) {
                IO.print(matriz[i][j] + "\t| "); // Imprime el valor, tabulación y separador de columna

                if (i == j) {
                    sumaDiagonal += matriz[i][j];
                }
            }
            IO.println(); // Salto de línea al finalizar cada fila
        }

        System.out.println("\nLa suma de la diagonal es: " + sumaDiagonal);
    }
}