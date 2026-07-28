package Arreglos;

import java.util.Scanner;

public class EjemploArreglosBuscarNumero {
    public static void main(String[] args) {

        int[] a = new int[10];

        Scanner entrada = new Scanner(System.in);

        for (int i = 0; i < a.length; i++){
            System.out.println("Ingrese un número: ");
            a[i] = entrada.nextInt();
        }

        System.out.println("\r\nIngrese un número a buscar: ");
        int num = entrada.nextInt();
        int i = 0;

        for (; i < a.length && a[i] != num; i ++){}
        if (i == a.length){
            System.out.println("Número no encontrado");
        } else if (a[i] == num) {
            System.out.println("Encontrado en la posición: " + i);
        }
    }
}