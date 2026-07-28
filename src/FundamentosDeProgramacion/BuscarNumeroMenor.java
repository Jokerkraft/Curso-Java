package FundamentosDeProgramacion;

import java.util.Scanner;

public class BuscarNumeroMenor {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de números a comparar (mínimo 10): ");
        int cantidad = entrada.nextInt();

        // Validamos que el usuario ingrese al menos 10 valores
        if (cantidad <= 10){
            System.err.println("Error: Debe ingresar una cantidad igual o mayor a 10");
            return;
        }

        // Creamos nuestra variable para almacenar el número menor
        int numeroMenor = Integer.MAX_VALUE;

        // Iteramos el número de veces indicado por el usuario
        for (int i = 0; i < cantidad; i++){
            System.out.println("Ingrese un número entero" + (i + 1) + ": ");
            int numeroActual = entrada.nextInt();

            // Validamos si el número que acabamos de ingresar es menor, entonces lo reemplazamos
            if (numeroActual < numeroMenor){
                numeroMenor = numeroActual;
            }
        }

        System.out.println("\nEl número menor ingresado es: " + numeroMenor);

        if (numeroMenor < 10){
            System.out.println("El número es menor que 10!");
        } else {
            System.out.println("El número menor es igual o mayor que 10");
        }
    }
}
