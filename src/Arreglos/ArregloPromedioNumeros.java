package Arreglos;

import java.util.Scanner;

/*
Leer 7 números por teclado para llenar un arreglo y a continuación calcular el promedio
de los números positivos, el promedio de los negativos y contar el número de ceros.
 */

public class ArregloPromedioNumeros {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] num = new int[7];
        int promPos = 0, promNeg = 0, contPos = 0, contNeg = 0, contCero = 0;

        System.out.println("Ingrese 7 números (negativos, positivos o ceros): ");
        for (int i = 0; i < 7; i++){
            num[i] = entrada.nextInt();
        }

        for (int i = 0; i < num.length; i++){
            if (num[i] == 0){
                contCero++;
            } else if (num[i] > 0){
                promPos = promPos + num[i];
                contPos++;
            } else {
                promNeg = promNeg + num[i];
                contNeg++;
            }
        }

        if (contPos == 0){
            System.out.println("No se pudo calcular el promedio de números positivos");
        } else {
            System.out.println("El promedio de los positivos es: " + (float) promPos / contPos);
        }

        if (contNeg == 0){
            System.out.println("No se pudo calcular el promedio de números negativos");
        } else {
            System.out.println("El promedio de los negativos es: " + (float) promNeg / contNeg);
        }

        System.out.println("El contador de ceros es de: "+ contCero);
    }
}
