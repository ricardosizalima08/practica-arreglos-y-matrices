/**
 * @author Ricardo Esteban Sizalima Sanmartin
 */
package matrices;

import java.util.Scanner;

public class Ejercicio07 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[][] tabla = new int[4][4];
        long total = 0;
        System.out.println("Escribe dieciséis enteros en el orden de las filas:");
        for (int f = 0; f < tabla.length; f++) {
            for (int c = 0; c < tabla[f].length; c++) {
                tabla[f][c] = teclado.nextInt();
                total += tabla[f][c];
            }
        }
        System.out.println("Suma de toda la matriz = " + total);
        teclado.close();
    }
}
