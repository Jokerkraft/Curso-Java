package FundamentosDeProgramacion;

import java.util.Scanner;

public class OrdenarNumerosTernario {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Solicitamos los números al usuario
        System.out.println("Ingrese el primer número: ");
        int n1 = entrada.nextInt();

        System.out.println("Ingrese el segundo número: ");
        int n2 = entrada.nextInt();

        // Validamos para identificar el mayor y el menor
        int mayor = (n1 > n2) ? n1: n2;
        int menor = (n1 > n2) ? n2 : n1;

        // Mostramos el resultado
        System.out.println("====NÚMEROS ORDENADOS====");
        System.out.println("De mayor a menor: " + mayor + ", " + menor);
    }
}
