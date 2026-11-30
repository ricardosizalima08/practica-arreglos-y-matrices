/**
 * @author Ricardo Esteban Sizalima Sanmartin
 */
package matrices;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        long[][] tabla = new long[3][5];
        System.out.println("Escribe quince enteros en el orden de las filas:");
        for (int f = 0; f < tabla.length; f++) {
            for (int c = 0; c < tabla[f].length; c++) {
                long numero = teclado.nextInt();
                int ajuste = f * c;
                tabla[f][c] = numero + ajuste;
            }
        }

        for (long[] fila : tabla) {
            String linea = "" + fila[0];
            for (int c = 1; c < fila.length; c++) {
                linea += "   " + fila[c];
            }
            System.out.println(linea);
        }
        teclado.close();
    }
}
