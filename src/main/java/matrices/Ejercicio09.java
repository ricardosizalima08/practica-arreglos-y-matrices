/**
 * @author Ricardo Esteban Sizalima Sanmartin
 */
package matrices;

import java.util.Scanner;

public class Ejercicio09 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[][] tabla = new int[5][5];
        System.out.println("Escribe veinticinco enteros en el orden de las filas:");
        for (int[] fila : tabla) {
            for (int c = 0; c < fila.length; c++) {
                fila[c] = teclado.nextInt();
            }
        }

        int mayor = tabla[0][0];
        int menor = mayor;
        for (int[] fila : tabla) {
            for (int valor : fila) {
                if (valor > mayor) {
                    mayor = valor;
                } else if (valor < menor) {
                    menor = valor;
                }
            }
        }
        System.out.println("Mayor valor = " + mayor);
        System.out.println("Menor valor = " + menor);
        teclado.close();
    }
}
