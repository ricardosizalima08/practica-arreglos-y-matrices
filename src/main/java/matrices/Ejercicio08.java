/**
 * @author Ricardo Esteban Sizalima Sanmartin
 */
package matrices;

import java.util.Scanner;

public class Ejercicio08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[][] tabla = new int[4][4];
        System.out.println("Escribe dieciséis enteros en el orden de las filas:");
        for (int f = 0; f < tabla.length; f++) {
            for (int c = 0; c < tabla[f].length; c++) {
                tabla[f][c] = teclado.nextInt();
            }
        }

        long total = 0;
        String diagonal = "Diagonal principal:";
        for (int i = 0; i < tabla.length; i++) {
            int valor = tabla[i][i];
            diagonal += " " + valor;
            total += valor;
        }
        System.out.println(diagonal);
        System.out.println("Suma de la diagonal = " + total);
        teclado.close();
    }
}
