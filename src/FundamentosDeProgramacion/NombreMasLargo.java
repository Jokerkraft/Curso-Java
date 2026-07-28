package FundamentosDeProgramacion;

import javax.swing.*;

public class NombreMasLargo {
    public static void main(String[] args) {

        // Pedimos los nombres completos
        String p1 = JOptionPane.showInputDialog(null,"Ingresa el nombre completo de la persona1 :");
        String p2 = JOptionPane.showInputDialog(null,"Ingresa el nombre completo de la persona2 :");
        String p3 = JOptionPane.showInputDialog(null,"Ingresa el nombre completo de la persona3 :");

        // Extraemos solo el primer nombre
        String n1 = p1.split(" ")[0];
        String n2 = p2.split(" ")[0];
        String n3 = p3.split(" ")[0];

        // Obtenemos la cantidad de caracteres de cada primer nombre
        int l1 = n1.length();
        int l2 = n2.length();
        int l3 = n3.length();

        // Creamos una variable para almacenar el ganador
        String personaMasLarga;

        // Validamos para encontrar el nombre el mayor
        if (l1 >= l2 && l1 >= l3){
            personaMasLarga = p1;
        } else if (l2 >= l1 && l2 >= l3) {
            personaMasLarga = p2;
        } else {
            personaMasLarga = p3;
        }

        // Mostramos el resultado
        JOptionPane.showMessageDialog(null,personaMasLarga + " tiene el nombre más largo");
    }
}
