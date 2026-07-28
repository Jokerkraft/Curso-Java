package Herencia2;

public class AlmacenVerduleria {
    public static void main(String[] args) {
        Producto[] inventario = new Producto[8];

        inventario[0] = new Lacteo("Leche Entera", 25.50, 1, 8);
        inventario[1] = new Lacteo("Yogurt Griego", 45.00, 2, 15);

        inventario[2] = new Fruta("Manzana Roja", 35.00, 1.2, "Rojo");
        inventario[3] = new Fruta("Plátano Chiapas", 22.00, 0.8, "Amarillo");

        inventario[4] = new Limpieza("Detergente Líquido", 89.90, "Activos Biodegradables", 3.0);
        inventario[5] = new Limpieza("Desinfectante Pino", 32.50, "Aceite de pino", 1.0);

        inventario[6] = new NoPerecible("Atún en Agua", 19.50, 140, 120);
        inventario[7] = new NoPerecible("Arroz Integral", 28.00, 1000, 360);

        System.out.println("====== DETALLE COMPLETO DEL ALMACÉN ======\n");

        for (Producto prod : inventario) {
            System.out.println("--- Producto: " + prod.getNombre() + " ---");
            System.out.println("Precio: $" + prod.getPrecio());

            if (prod instanceof Lacteo) {
                Lacteo l = (Lacteo) prod;
                System.out.println("Tipo: Lácteo");
                System.out.println("Cantidad: " + l.getCantidad() + " unidades");
                System.out.println("Proteínas: " + l.getProteinas() + "g");
            } else if (prod instanceof Fruta) {
                Fruta f = (Fruta) prod;
                System.out.println("Tipo: Fruta");
                System.out.println("Peso: " + f.getPeso() + " kg");
                System.out.println("Color: " + f.getColor());
            } else if (prod instanceof Limpieza) {
                Limpieza limp = (Limpieza) prod;
                System.out.println("Tipo: Limpieza");
                System.out.println("Componentes: " + limp.getComponentes());
                System.out.println("Volumen: " + limp.getLitros() + " L");
            } else if (prod instanceof NoPerecible) {
                NoPerecible np = (NoPerecible) prod;
                System.out.println("Tipo: No Perecible");
                System.out.println("Contenido: " + np.getContenido() + "g");
                System.out.println("Calorías: " + np.getCalorias() + " kcal");
            }
        }  System.out.println();
    }
}
