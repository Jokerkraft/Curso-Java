package FundamentosDeProgramacion;

import java.util.Scanner;

public class MultiplicarSInSimbolo {
    public static void main(String[] args) {

        // Agregamos las entradas y asignamos nuestras variables
        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese el número n1: ");
        int n1 = entrada.nextInt();

        System.out.println("Ingrese el número n2: ");
        int n2 = entrada.nextInt();
        int res = 0;

        // Verificamos si los números que asignamos son positivos o negativos
        boolean positivoN2 = n2 > -1;
        boolean positivoN1 = n1 > -1;

        // Calculamos el valor absoluto de n1
        int absolutoN1 = positivoN1 ? n1: -n1;

        // Sumamos las veces necesarias tanto del valor de n1 como el valor de n2
        for(int i = 0; i < absolutoN1; i++){
            res += n2;
        }

        // Si ambos son negativos o si solo uno es negativo, invertimos el signo
        if (!positivoN1 && !positivoN2 || !positivoN1){
            res = - res;
        }

        System.out.println("El resultado es: " + res);
    }
}
