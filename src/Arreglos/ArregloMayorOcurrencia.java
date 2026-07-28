package Arreglos;

/*
Para la tarea se debe crear un arreglo con 10 elementos (enteros en el rango de 1 a 9).
Escriba un programa que imprima el número que tiene más ocurrencias en el arreglo
y también imprimir la cantidad de veces que aparece en el arreglo.
Por ejemplo, para el arreglo: {1, 2, 3, 3, 4, 5, 5, 5, 6, 7}
 */

import java.util.Scanner;

public class ArregloMayorOcurrencia {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Creamos nuestro primer arreglo de 10 números
        int[] num = new int[10];
        int n;

        // Ingresamos 10 números y validamos que sea entre el rango del 1 al 9
        for (int i = 0; i < 10; i++){
            do {
                System.out.print("Ingrese un número (del 1 al 9): ");
                n = entrada.nextInt();

                if (n < 1 || n > 9){
                    System.out.println("Número fuera de rango. Inténtelo de nuevo");
                }
            } while (n < 1 || n > 9);

            num[i] = n;
        }

        // Creamos un segundo arreglo par la cantidad de veces
        int[] cantidadVeces = new int[10];

        // Llenamos este arreglo con las cantidades de ocurrencia de los números del primer arreglo
        for (int i = 0; i < num.length; i++){
            int cantidad = 0;
            for (int j = 0; j < num.length; j++){
                if(num[i] == num[j]){
                    cantidad++;
                }
            }
            cantidadVeces[i] = cantidad;
        }

        // Conseguimos el valor más ocurrente (más repetido) y la posición del numéro más repetido
        int posicion = 0, max = 0;
        for (int i = 0; i < 10; i++){
            if (max < cantidadVeces[i]) {
                max = cantidadVeces[i];
                posicion = i;
            }
        }
        System.out.println("La mayor ocurrencia es: " + max);
        System.out.println("El número que más se repite es: " + num[posicion]);
        System.out.println("El número " + num[posicion] + " está repetido " + max + " veces");
    }
}
