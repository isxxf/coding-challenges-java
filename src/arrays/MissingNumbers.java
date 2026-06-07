package arrays;

import java.util.Arrays;

// Dado un array de enteros y un número n,
// devuelve un array con todos los números del rango [1, n]
// que no aparecen en el array de entrada.
// El resultado debe estar ordenado de menor a mayor.
// https://coding-challenges.dev/problems/numeros-faltantes-en-rango

public class MissingNumbers {
    public static int[] missingNumbers(int[] arr, int n) {
        int[] arr2 = new int[n];
        int cont = 1;
        int i = 0;
        int j = 0;
        while (cont <= n) {
            if(i < arr.length) {
                if (arr[i] == cont) {
                    i++;
                    cont++;
                } else if (arr[i] > cont) {
                    arr2[j++] = cont;
                    cont++;
                } else if (arr[i] < cont) {
                    i++;
                }
            } else {
                arr2[j++] = cont;
                cont++;
            }
        }
        return Arrays.copyOf(arr2, j);
    }
}
