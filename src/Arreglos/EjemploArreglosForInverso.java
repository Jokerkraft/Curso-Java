package Arreglos;

import java.util.Arrays;

public class EjemploArreglosForInverso {
    public static void main(String[] args) {

        //String[] productos = new String[7];
        String[] productos = {"Kingston Pendrive 64GB", "Samsung Galaxy",
                "Disco Duro SSD Samsung Externo",
                "Macbook M5 Pro", "Asus Notebook",
                "Apple Watch", "Scooter Eléctrico"};

        int total = productos.length;

        /*
        productos[0] = "Kingston Pendrive 64GB";
        productos[1] = "Samsung Galaxy";
        productos[2] = "Disco Duro SSD Samsung Externo";
        productos[3] = "Macbook M5 Pro";
        productos[4] = "Asus Notebook";
        productos[5] = "Apple Watch";
        productos[6] = "Scooter Eléctrico";
         */

        Arrays.sort(productos);
        System.out.println("==== Usando for ====");
        for(int i = 0; i < total ; i++){
            System.out.println("Para índice " + i + " :" + productos[i]);
        }

        System.out.println("==== Usando for inverso ====");
        for (int i = 0; i < total; i++){
            System.out.println("para i = " + (total-1-i) + " valor: " + productos[total-1-i]);
        }

        System.out.println("==== Usando for inverso 2 ====");
        for (int i = total - 1; i >= 0; i--){
            System.out.println("para i = " + i + " valor " + productos[i]);
        }
    }
}
