/**
 * @author Ricardo Esteban Sizalima Sanmartin
 */
package matrices;

import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double[] datos = new double[10];
        System.out.println("Escribe diez números reales separados por espacios:");
        for (int i = 0; i < datos.length; i++) {
            datos[i] = teclado.nextDouble();
        }

        double total = 0;
        for (double dato : datos) {
            total += dato;
        }
        System.out.println("Suma total = " + total);
        System.out.println("Promedio = " + total / datos.length);
        teclado.close();
    }
}
