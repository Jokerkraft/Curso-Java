package Arreglos;

/*
Escriba un programa que imprima el número más alto de un arreglo de 7 elementos
(de rango 11 a 99), por ejemplo {14, 33, 15, 36, 78, 21, 43},
si se repite un valor considerar uno solo.
 */

import java.util.Scanner;

public class ArregloNumeroMayor {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] num = new int[7];

        System.out.println("Ingrese 7 números (del 11 al 99): ");
        for (int i = 0; i < 7; i++) {
            int n;
            do {
                n = entrada.nextInt();
                if (n < 11 || n > 99) {
                    System.err.println("Número fuera de rango. Intentelo de nuevo");
                }
            } while (n < 11 || n > 99);

            num[i] = n;
        }

        int max = num[0];
        for (int i = 0; i < 7; i++){
            max = (max > num[i]) ? max :num[i];
        }

        System.out.println("El número más alto es: " + max);
    }
}
