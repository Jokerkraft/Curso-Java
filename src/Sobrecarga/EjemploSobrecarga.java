package Sobrecarga;

public class EjemploSobrecarga {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("Sumar int: " + calc.sumar(12,5));
        System.out.println("Sumar float: " + calc.sumar(10.0F,5F));
        System.out.println("Sumar float-int: " + calc.sumar(10f,5));
        System.out.println("Sumar int-float: " + calc.sumar(10,5.0F));
        System.out.println("Sumar double: " + calc.sumar(10.0,4.0));;
        System.out.println("Sumar string: " + calc.sumar("10","5"));
        System.out.println("Sumar tres int: " + calc.sumar(10,5,7));

        System.out.println("Sumar long: " + calc.sumar(10L,5L));
        System.out.println("Sumar int: " + calc.sumar(10,'@'));
        System.out.println("Sumar float-int: " + calc.sumar(10F,'@'));

    }
}
