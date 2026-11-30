/**
 * @author Ricardo Esteban Sizalima Sanmartin
 */
package matrices;

import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] datos = new int[15];
        System.out.println("Escribe quince enteros separados por espacios:");
        for (int i = 0; i < datos.length; i++) {
            datos[i] = teclado.nextInt();
        }

        int mayor = datos[0];
        int menor = datos[0];
        int lugarMayor = 0;
        int lugarMenor = 0;
        for (int i = 1; i < datos.length; i++) {
            if (datos[i] > mayor) {
                mayor = datos[i];
                lugarMayor = i;
            } else if (datos[i] < menor) {
                menor = datos[i];
                lugarMenor = i;
            }
        }
        System.out.println("Mayor: " + mayor + " (posición " + lugarMayor + ")");
        System.out.println("Menor: " + menor + " (posición " + lugarMenor + ")");
        teclado.close();
    }
}
