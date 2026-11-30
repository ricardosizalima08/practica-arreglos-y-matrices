/**
 * @author Ricardo Esteban Sizalima Sanmartin
 */
package matrices;

import java.util.Scanner;

public class Ejercicio06 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[][] tabla = new int[3][4];
        System.out.println("Escribe doce enteros en el orden de las filas:");
        for (int[] fila : tabla) {
            for (int columna = 0; columna < fila.length; columna++) {
                fila[columna] = teclado.nextInt();
            }
        }

        for (int[] fila : tabla) {
            String linea = "" + fila[0];
            for (int columna = 1; columna < fila.length; columna++) {
                linea += "   " + fila[columna];
            }
            System.out.println(linea);
        }
        teclado.close();
    }
}
