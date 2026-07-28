package FundamentosDeProgramacion;

import java.util.Scanner;

public class ControlEstanqueGasolina {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese la medición actual del estanque (en litros): ");
        double capacidadActual = entrada.nextDouble();

        System.out.println("=====ESTADO DEL TANQUE=====");

        // Evaluamos mediante el condicional los rangos solicitados
        if (capacidadActual == 70){
            System.out.println("Estanue lleno");
        } else if (capacidadActual >= 60 && capacidadActual < 70) {
            System.out.println("Estanque casi lleno");
        } else if (capacidadActual >= 40 && capacidadActual < 60) {
            System.out.println("Estanque 3/4");
        } else if (capacidadActual >= 20 && capacidadActual < 35) {
            System.out.println("Suficiente");
        } else if (capacidadActual >= 1 && capacidadActual < 20) {
            System.out.println("Insuficiente");
        } else {
            System.out.println("Medida fuera del rango");
        }
    }
}
