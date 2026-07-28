package Matrices;

import java.util.Scanner;

public class MatrizImprimirX {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese el tamaño de la matriz (m x m): ");
        int m = entrada.nextInt();

        if (m == 0){
            System.out.println("ERROR");
            System.exit(1);
        }

        for (int i = 0; i < m; i++){
            for (int j = 0; j < m; j++){

                if (i == j || (j == m - i - 1)) {
                    System.out.println("X");
                } else {
                    System.out.println("_");
                }
            }
            System.out.println();
        }
    }
}
