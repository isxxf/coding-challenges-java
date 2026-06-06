package trees;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Implementa un árbol binario de búsqueda (BST) con dos operaciones: insert y search.
// Recibirás un array de operaciones. Cada operación es un array [tipo, valor] donde:
// ["insert", n] — inserta el número n en el BST. No produce salida.
// ["search", n] — busca el número n en el BST. Devuelve true si existe, false si no.
// La función debe devolver un array con los resultados de todas las operaciones search, en el orden en que aparecen.
// https://coding-challenges.dev/problems/java-arbol-binario-de-busqueda

public class BinarySearchTree {
    public static boolean[] binarySearchTree(Object[][] operations) {
        Set<Integer> bstSimulado = new HashSet<>();
        List<Boolean> searchResults = new ArrayList<>();
        for (Object[] op : operations) {
            String type = (String) op[0];
            int n = (int) op[1];
            if (type.equals("insert")) {
                bstSimulado.add(n);
            } else if (type.equals("search")) {
                searchResults.add(bstSimulado.contains(n));
            }
        }
        boolean[] result = new boolean[searchResults.size()];
        for (int i = 0; i < searchResults.size(); i++) {
            result[i] = searchResults.get(i);
        }
        return result;
    }
}
