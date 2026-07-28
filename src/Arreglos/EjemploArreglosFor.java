package Arreglos;

import java.util.Arrays;

public class EjemploArreglosFor {
    public static void main(String[] args) {

        String[] productos = new String[7];
        int total = productos.length;

        productos[0] = "Kingston Pendrive 64GB";
        productos[1] = "Samsung Galaxy";
        productos[2] = "Disco Duro SSD Samsung Externo";
        productos[3] = "Macbook M5 Pro";
        productos[4] = "Asus Notebook";
        productos[5] = "Apple Watch";
        productos[6] = "Scooter Eléctrico";

        Arrays.sort(productos);
        System.out.println("==== Usando for ====");
        for(int i = 0; i < total ; i++){
            System.out.println("Para índice " + i + " :" + productos[i]);
        }

        System.out.println("==== Usando for each ====");
        for (String prod: productos){
            System.out.println("prod = " + prod);
        }

        System.out.println("==== Usando while ====");
        int i = 0;
        while( i < total){
            System.out.println("Para índice " + i + " :" + productos[i]);
            i++;
        }

        System.out.println("==== Usando do while ====");
        int j = 0;
        do {
            System.out.println("Para índice " + j + " :" + productos[j]);
            j++;
        }while( j < total);

        int[] numeros = new int[10];

        int totalNum = numeros.length;
        for (int k = 0; k < totalNum; k++){
            numeros[k] = k*3;
        }

        for (int k = 0; k < totalNum; k++){
            System.out.println("numeros = " + numeros[k]);
        }

    }
}
