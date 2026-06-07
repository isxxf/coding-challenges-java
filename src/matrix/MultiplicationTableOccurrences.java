package matrix;

// Imagina una tabla de multiplicación de N × N,
// donde el valor en la fila i y columna j (con índice basado en 1) es i × j.
// Dado los enteros N y X, escribe una función que devuelva cuántas veces
// aparece X como valor en la tabla de multiplicación de N × N.
// https://coding-challenges.dev/problems/java-conteo-tabla-multiplicacion

public class MultiplicationTableOccurrences {
    // Solucion 1 (O(n²))
    public static int countInMultiplicationTableMatrix(int n, int x) {
        int cont = 0;
        int[][] matriz = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = (i + 1) * (j + 1);
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] == x) {
                    cont++;
                }
            }
        }
        return cont;
    }

    // Solucion 2 (O(n))
    public static int countInMultiplicationTableDivisors(int n, int x) {
        int cont = 0;
        for (int i = 1; i <= n; i++) {
            if (x % i == 0) {
                int j = x / i;
                if (j <= n) {
                    cont++;
                }
            }
        }
        return cont;
    }
}
