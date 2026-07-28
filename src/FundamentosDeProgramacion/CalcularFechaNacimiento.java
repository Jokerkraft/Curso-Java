package FundamentosDeProgramacion;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class CalcularFechaNacimiento {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese una fecha de nacimiento con formato (yyyy-MM-dd): ");
        String fechaStr = entrada.nextLine();

        // Formato para leer la entrada del usuario
        DateFormat dfEntrada = new SimpleDateFormat("yyyy-MM-dd");

        try {
            Date fechaNac = dfEntrada.parse(fechaStr);
            Date actual = new Date();

            DateFormat dfConversion = new SimpleDateFormat("yyyyMMdd");

            // Convertimos ambas fechas a números enteros largos
            int antes = Integer.parseInt(dfConversion.format(fechaNac));
            int despues = Integer.parseInt(dfConversion.format(actual));

            // Restamos las fechas y las dividimos entre 1000
            int edad = (despues - antes) / 10000;

            System.out.println("Su edad es: " + edad + " años.");

        } catch (ParseException e) {
            System.err.println("Error: El formato de fecha no es válido!");
        }
    }
}