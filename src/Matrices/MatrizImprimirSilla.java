package Matrices;

import java.util.Scanner;

public class MatrizImprimirSilla {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese el tamaño de la matriz (m x m): ");
        int m = entrada.nextInt();
        int[][] matriz = new int[m][m];

        if (m == 0) {
            System.out.println("ERROR");
            System.exit(1);
        }

        // Llenamos la matriz en forma de la figura de silla en base al número
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {

                if (j == 0 || (i == m / 2 && j != 0 && j != m - 1) || (j == m - 1 && i >= m / 2)) {
                    matriz[i][j] = 1;
                } else {
                    matriz[i][j] = 0;
                }
            }
        }

        // Recorremos los elementos de la matriz y los mostramos en figura de una silla
        for (int i = 0; i < m; i++){
            for (int j = 0; j < m; j++){
                System.out.println(matriz[i][j]);
            }
            System.out.println();
        }
    }
}

