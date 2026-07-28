package Arreglos;

import java.util.Scanner;

public class EjemploArregloNotasAlumnos {
    public static void main(String[] args) {

        double[] claseMatematicas, claseFisica, claseLenguaje;
        double sumNotasMatematicas = 0, sumNotasFisica = 0, sumNotasLenguaje = 0;

        claseMatematicas = new double[7];
        claseFisica = new double[7];
        claseLenguaje = new double[7];

        Scanner entrada = new Scanner(System.in);
        System.out.println("Ingrese 7 notas de estudiantes para matemáticas");
        for (int i = 0; i < claseMatematicas.length; i++){
            claseMatematicas[i] = entrada.nextDouble();
        }

        System.out.println("Ingrese 7 notas de estudiantes para física");
        for (int i = 0; i < claseFisica.length; i++){
            claseFisica[i] = entrada.nextDouble();
        }

        System.out.println("Ingrese 7 notas de estudiantes para lenguaje");
        for (int i = 0; i < claseLenguaje.length; i++){
            claseLenguaje[i] = entrada.nextDouble();
        }

        for (int i = 0; i < 7; i++){
            sumNotasMatematicas += claseMatematicas[i];
            sumNotasFisica += claseFisica[i];
            sumNotasLenguaje += claseLenguaje[i];
        }

        double promedioMatematicas = (sumNotasMatematicas/claseMatematicas.length);
        double promedioFisica = (sumNotasMatematicas/claseFisica.length);
        double promedioLenguaje = (sumNotasLenguaje/claseLenguaje.length);

        System.out.println("Promedio de matemáticas: " + promedioMatematicas);
        System.out.println("Promedio de física: " + promedioFisica);
        System.out.println("Promedio de lenguaje: " + promedioLenguaje);
        System.out.println("Promedio total del curso: " +
                (promedioMatematicas + promedioFisica + promedioLenguaje / 3));

        System.out.println("Ingrese el número de control del alumno (de 0-6): ");
        int ctrol = entrada.nextInt();
        double promedioAlumno = (claseLenguaje[ctrol] + claseFisica[ctrol] + claseMatematicas[ctrol] / 3);
        System.out.println("Promedio alumno nro " + ctrol + " : " + promedioAlumno);
    }
}
