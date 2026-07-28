package AppFacturas;

import java.util.Scanner;

public class EjemploFactura {
    public static void main(String[] args) {

        Cliente cliente = new Cliente();
        cliente.setNif("5555-5");
        cliente.setNombre("Oskar");

        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese la descripción de la factura: ");
        String desc = entrada.nextLine();
        Factura factura = new Factura(desc, cliente);

        Producto producto;


        System.out.println();

        for (int i = 0; i < 5; i++) {
            producto = new Producto();
            System.out.print("Ingrese producto No.: " + producto.getCodigo() + ": ");
            producto.setNombre(entrada.nextLine());

            System.out.print("Ingrese el precio: ");
            producto.setPrecio(entrada.nextFloat());

            System.out.print("Ingrese la cantidad: ");

            factura.addItem(new ItemFactura(entrada.nextInt(), producto));

            System.out.println();
            entrada.nextLine();
        }

        System.out.println(factura);
    }
}
