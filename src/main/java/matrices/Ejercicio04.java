/**
 * @author Ricardo Esteban Sizalima Sanmartin
 */
package matrices;

import java.util.Scanner;

public class Ejercicio04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] datos = new int[20];
        System.out.println("Escribe veinte enteros separados por espacios:");
        for (int i = 0; i < datos.length; i++) {
            datos[i] = teclado.nextInt();
        }

        int impares = 0;
        long sumaImpares = 0;
        long sumaPares = 0;
        for (int dato : datos) {
            if (dato % 2 != 0) {
                impares++;
                sumaImpares += dato;
            } else {
                sumaPares += dato;
            }
        }
        int pares = datos.length - impares;
        System.out.println("Pares: " + pares + " | suma: " + sumaPares);
        System.out.println("Impares: " + impares + " | suma: " + sumaImpares);
        teclado.close();
    }
}
