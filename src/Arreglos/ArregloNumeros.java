package Arreglos;

/*
Leer 10 números enteros desde el teclado para llenar un arreglo de 10 elementos.
Luego debemos mostrarlos en el siguiente orden: el último, el primero,
el penúltimo, el segundo, el antepenúltimo, el tercero, y así sucesivamente
 */

import java.util.Scanner;

public class ArregloNumeros {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int[] num = new int[10];

        for (int i = 0; i < num.length; i++){
            System.out.print("Ingrese un número: ");
            num[i] = entrada.nextInt();
        }

        for (int i = 0; i <= 4; i++){
            System.out.println(num[9-i]);
            System.out.println(num[i]);
        }

    }
}
