package POOClasesAbstractas.ProgramaCatalogo;

import java.util.Date;

public class ProgramaCatalogo {
    public static void main(String[] args) {
        IProducto[] productos = new IProducto[6];

        productos[0] = new IPhone(25000, "Apple", "Naranja", "17 Pro Max");
        productos[1] = new IPhone(18000, "Apple", "Azul medianoche", "17");
        productos[2] = new TvLcd(15000, "Sony", 55);
        productos[3] = new TvLcd(12000, "Samsung", 50);
        productos[4] = new Libro(350, new Date(), "Erich Gamma", "Patrones de Diseño", "Addison-Wesley");
        productos[5] = new Comics(500,new Date(), "Stan Lee", "SpiderHome", "Marvel", "Spiderman");

        for (IProducto prod : productos) {
            System.out.println("==========================");
            System.out.println("Tipo: " + prod.getClass().getSimpleName());
            System.out.println("Precio lista: $" + prod.getPrecio());
            System.out.println("Precio venta: $" + prod.getPrecioVenta());

            if (prod instanceof IElectronico) {
                IElectronico electronico = (IElectronico) prod;
                System.out.println("Fabricante: " + electronico.getFabricante());

                if (prod instanceof IPhone) {
                    IPhone iPhone = (IPhone) prod;
                    System.out.println("Modelo: " + iPhone.getModelo());
                    System.out.println("Color: " + iPhone.getColor());
                } else if (prod instanceof TvLcd) {
                    TvLcd tvLcd = (TvLcd) prod;
                    System.out.println("Pulgadas: " + tvLcd.getPulgada() + "\"");
                }
            }

            if (prod instanceof Libro) {
                Libro libro = (Libro) prod;
                System.out.println("Titulo: " + libro.getTitulo());
                System.out.println("Autor: " + libro.getAutor());
                System.out.println("Editorial: " + libro.getEditorial());
                System.out.println("Fecha de Publicación: " + libro.getFechaPublicacion());

                if (prod instanceof Comics) {
                    Comics comics = (Comics) prod;
                    System.out.println("Personaje Principal: " + comics.getPersonaje());
                }

            }
        }
    }
}
