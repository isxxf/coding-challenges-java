package dynamicprogramming;

// Dada una lista de enteros, escribe una función que devuelva la mayor suma
// posible seleccionando números en posiciones no adyacentes. No puedes elegir
// dos números que estén en posiciones consecutivas del array.
// Si todos los números son negativos o el array está vacío,
// devuelve 0 (no estás obligado a seleccionar ningún elemento).
// https://coding-challenges.dev/problems/largest-non-adjacent-sum

public class LargestNonAdjacentSum {
    public static int largestNonAdjacentSum(int[] arr) {
        int tam = arr.length;
        int incluido = 0;
        int excluido = 0;
        if (tam != 0) {
            for (int i = 0; i < tam; i++) {
                int temp = incluido;
                incluido = excluido + Math.max(0, arr[i]);
                excluido = Math.max(excluido, temp);
            }
            return Math.max(incluido, excluido);
        }
        return 0;
    }
}
