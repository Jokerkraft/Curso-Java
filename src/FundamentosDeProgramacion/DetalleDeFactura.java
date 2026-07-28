package FundamentosDeProgramacion;

import java.util.Scanner;

public class DetalleDeFactura {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Recibir los datos de la factura
        System.out.println("Ingrese el nombre de su factura: ");
        String factura = entrada.nextLine();

        // Recibir los 2 precios de los productos
        System.out.println("Ingrese el precio de su primer producto: ");
        double precio1 = entrada.nextDouble();

        System.out.println("Ingrese el precio de su segundo producto: ");
        double precio2 = entrada.nextDouble();

        // Cálculo
        double totalBruto = precio1 + precio2;
        double impuesto = totalBruto * 0.19;
        double totalNeto = totalBruto + impuesto;

        // Mostramos el resultado
        String resultado = "La factura " + factura +  " tiene un total bruto de " + totalBruto
                + ", con un impuesto de " + impuesto + " y el monto después del impuesto es de " + totalNeto;

        System.out.println("====RESULTADO DE LA FACTURA====");
        System.out.println(resultado);
    }
}
