package POO;

import java.util.Date;

public class EjemploOrdenes {
    public static void main(String[] args) {

        // --- ORDEN 1: Componentes de PC ---
        OrdenCompra orden1 = new OrdenCompra("Componentes de Hardware");
        orden1.setCliente(new Cliente("Oskar", "Cabrera"));
        orden1.setFecha(new Date());

        orden1.addProducto(new Producto("AMD", "Ryzen 7 7800X3D", 6800));
        orden1.addProducto(new Producto("ASUS", "ROG Strix B650-A", 4200));
        orden1.addProducto(new Producto("Corsair", "Vengeance DDR5 32GB", 2100));
        orden1.addProducto(new Producto("Kingston", "NV2 NVMe SSD 1TB", 1150));

        // --- ORDEN 2: Periféricos ---
        OrdenCompra orden2 = new OrdenCompra("Periféricos Setup");
        orden2.setCliente(new Cliente("Luis", "Chavero"));
        orden2.setFecha(new Date());

        orden2.addProducto(new Producto("Logitech", "G Pro X Superlight 2", 2900));
        orden2.addProducto(new Producto("Razer", "Huntsman V3 Pro", 4300));
        orden2.addProducto(new Producto("HyperX", "QuadCast S", 2700));
        orden2.addProducto(new Producto("Audio-Technica", "ATH-M50x", 3100));

        // --- ORDEN 3: Consolas y Gaming ---
        OrdenCompra orden3 = new OrdenCompra("Consolas y Entretenimiento");
        orden3.setCliente(new Cliente("Joker", "Kraft"));
        orden3.setFecha(new Date());

        orden3.addProducto(new Producto("Sony", "PlayStation 5 Pro", 14000));
        orden3.addProducto(new Producto("Nintendo", "Switch 2", 8500));
        orden3.addProducto(new Producto("Microsoft", "Xbox Series X Controller", 1200));
        orden3.addProducto(new Producto("Sega", "Genesis Mini 2", 2300));

        // --- IMPRESIÓN EN CONSOLA ---
        OrdenCompra[] ordenes = {orden1, orden2, orden3};

        for (OrdenCompra orden : ordenes) {
            System.out.println("==================================================");
            System.out.println("ORDEN ID: " + orden.getIdentificador());
            System.out.println("Descripción: " + orden.getDescripcion());
            System.out.println("Fecha: " + orden.getFecha());
            System.out.println("Cliente: " + orden.getCliente().getNombre() + " " + orden.getCliente().getApellido());
            System.out.println("--------------------------------------------------");
            System.out.println("Productos:");

            // Recorrido foreach usando el getter del arreglo
            for (Producto prod : orden.getProductos()) {
                System.out.println(" -> " + prod.getFabricante() + " - " + prod.getNombre() + " ($" + prod.getPrecio() + ")");
            }

            System.out.println("--------------------------------------------------");
            System.out.println("GRAN TOTAL: $" + orden.getGranTotal());
            System.out.println("==================================================\n");
        }
    }
}
