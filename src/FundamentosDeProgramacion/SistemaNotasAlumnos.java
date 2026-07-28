package FundamentosDeProgramacion;

import java.util.Scanner;

public class SistemaNotasAlumnos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double nota;
        int countNotas1 = 0;
        int countMayores5 = 0;
        int countMenores4 = 0;
        double sumaNotasMayores5 = 0;
        double sumaNotasMenores4 = 0;
        double notaTotal = 0;
        int notasIngresadas = 0; // Para calcular el promedio real si se sale antes

        boolean error = false;

        for (int i = 0; i < 20; i++) {
            System.out.print("Ingrese una nota (entre 1 y 7) N" + (1 + i) + ": ");
            nota = entrada.nextDouble();

            // Corrección: El 0 activa el error y rompe el bucle
            if (nota == 0) {
                error = true;
                break;
            }

            // Validación de rango por si ingresan algo incorrecto
            if (nota < 1 || nota > 7) {
                System.out.println("Nota inválida. Debe estar entre 1 y 7.");
                i--; // Repetir este turno del bucle
                continue;
            }

            // Contar notas con valor 1
            if (nota == 1) {
                countNotas1++;
            }

            // Clasificación de promedios
            if (nota > 5) {
                countMayores5++;
                sumaNotasMayores5 += nota;
            } else if (nota < 4) {
                countMenores4++;
                sumaNotasMenores4 += nota;
            }

            notaTotal += nota;
            notasIngresadas++; // Cuenta cuántas notas válidas se procesaron realmente
        }

        if (error) {
            System.err.println("Error: Se ingresó una nota con valor 0, el programa ha terminado.");
            System.exit(1);
        }

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("El número total de notas 1 es de: " + countNotas1);

        // Promedio mayores a 5
        if (countMayores5 == 0) {
            System.out.println("No se puede calcular el promedio de notas mayores a 5");
        } else {
            System.out.println("Promedio de notas mayores a 5: " + (sumaNotasMayores5 / countMayores5));
        }

        // Promedio menores a 4
        if (countMenores4 == 0) {
            System.out.println("No se puede calcular el promedio de notas menores a 4");
        } else {
            System.out.println("Promedio de notas menores a 4: " + (sumaNotasMenores4 / countMenores4));
        }

        // Promedio total (dividido por las notas reales ingresadas)
        if (notasIngresadas > 0) {
            double promedioTotalNotas = notaTotal / notasIngresadas;
            System.out.println("Promedio total de notas: " + promedioTotalNotas);
        }
    }
}