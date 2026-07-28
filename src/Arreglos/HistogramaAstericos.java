package Arreglos;


import java.util.Scanner;

/*
Escribir un programa que recorra un arreglo y genere un histograma en base a los valores de este.
El arreglo debe contener 12 elementos que corresponden a números enteros de rango 1 al 6.
Un histograma es una representación gráfica (de puntos o barra) de que tanto
un elemento aparece en un conjunto de datos, es decir debe mostrar la frecuencia
para todos los números del 1 al 6, incluso si no están presente en el arreglo.

Por ejemplo para el arreglo {4, 3, 4, 6, 6, 4, 1, 4, 5, 4, 1, 1} el histograma debería ser:
1: ***
2:
3: *
4: *****
5: *k
6: **
Para la tarea usaremos el asterisco(*) como representación gráfica para el histograma.
 */
public class HistogramaAstericos {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Creamos el arreglo de 12 elementos
        int[] arreglo = new int[12];

        // Creamos arreglo para contar las frecuencias
        int[] frecuencias = new int[7];

        // Ingresamos los 12 números enteros y validamos su rango entre 1 al 6
        for (int i = 0; i < 12; i++){
            System.out.print("Ingrese un número (del 1 al 6): ");
            int n;

            do {
                n = entrada.nextInt();
                if (n < 1 || n > 6){
                    System.out.println("Número fuera de rango. Inténtelo de nuevo");
                }
            } while (n < 1 || n > 9);

            // Guardamos el número en el arreglo original
            arreglo[i] = n;

            // Sumamos la frecuencia en su posición correspondiente
            frecuencias[n]++;
        }

        // Generamos e imprimimos el Histograma
        System.out.println("====== HISTOGRAMA ======");
        for (int numero = 0; numero <= 6; numero++){
            System.out.print(numero + ": ");

            // Imprimimos los astericos como indica en la frecuencia
            for (int j = 0; j < frecuencias[numero]; j++){
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
