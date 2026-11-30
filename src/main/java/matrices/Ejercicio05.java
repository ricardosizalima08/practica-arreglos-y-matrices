/**
 * @author Ricardo Esteban Sizalima Sanmartin
 */
package matrices;

import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        long[] ajustados = new long[12];
        System.out.println("Escribe doce enteros positivos separados por espacios:");
        for (int i = 0; i < ajustados.length; i++) {
            int valor;
            do {
                valor = teclado.nextInt();
                if (valor <= 0) {
                    System.out.println("Ingresa un positivo para la posición " + i + ":");
                }
            } while (valor <= 0);
            ajustados[i] = (long) valor + i;
        }

        System.out.println("Valores ajustados:");
        for (int i = 0; i < ajustados.length; i++) {
            System.out.println("Índice " + i + " -> " + ajustados[i]);
        }
        teclado.close();
    }
}
