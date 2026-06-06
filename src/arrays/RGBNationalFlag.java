package arrays;

// Dada una lista de caracteres que contiene únicamente los valores 'R', 'G' y 'B',
// ordena los elementos del arreglo de forma que todas las 'R' queden primero,
// las 'G' en el centro, y las 'B' al final. Solo puedes intercambiar elementos del arreglo.
// Hazlo en tiempo lineal y en su lugar (in-place).
// Por ejemplo, dado el arreglo ['G', 'B', 'R', 'R', 'B', 'R', 'G'],
// debe convertirse en ['R', 'R', 'R', 'G', 'G', 'B', 'B'].
// https://coding-challenges.dev/problems/java-bandera-nacional-rgb

public class RGBNationalFlag {
    public static String[] segregateRGB(String[] colors) {
        int i = 0;
        int izq = 0;
        int der = colors.length - 1;
        String colorTemp = "";
        while (i <= der) {
            if (colors[i].equals("R")) {
                colorTemp = colors[izq];
                colors[izq] = colors[i];
                colors[i] = colorTemp;
                izq++;
                i++;
            }else if (colors[i].equals("G")) {
                i++;
            }else if (colors[i].equals("B")) {
                colorTemp = colors[der];
                colors[der] = colors[i];
                colors[i] = colorTemp;
                der--;
            }
        }
        return colors;
    }
}
