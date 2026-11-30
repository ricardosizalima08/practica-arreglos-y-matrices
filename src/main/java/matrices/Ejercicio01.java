/**
 * @author Ricardo Esteban Sizalima Sanmartin
 */
package matrices;

import java.util.Scanner;

public class Ejercicio01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] valores = new int[10];
        System.out.println("Escribe diez enteros separados por espacios:");
        int indice = 0;
        while (indice < valores.length) {
            valores[indice] = teclado.nextInt();
            indice++;
        }

        for (int i = 0; i < valores.length; i++) {
            System.out.println("Posición " + i + ": " + valores[i]);
        }
        teclado.close();
    }
}
