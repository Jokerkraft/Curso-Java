package FundamentosDeProgramacion;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class MenuIterativo {
    public static void main(String[] args) {
        System.setProperty("sun.java2d.uiScale", "2");
        int indice = 0;
        do {
            Map<String, Integer> opciones = new HashMap<>();
            opciones.put("Actualizar", 1);
            opciones.put("Eliminar", 2);
            opciones.put("Agregrar", 3);
            opciones.put("Listar", 4);
            opciones.put("Salir", 5);

            Object[] opArreglo = opciones.keySet().toArray();
            Object opcion = JOptionPane.showInputDialog(null,
                    "Seleccione un Operación", "Mantenedor de Usuario", JOptionPane.INFORMATION_MESSAGE, null, opArreglo, opArreglo[0]);

            if (opcion == null ){
                JOptionPane.showMessageDialog(null,"Debe seleccionar una operación");
            } else {
                indice = opciones.get(opcion.toString());

                String mensaje = null;

                switch (indice){
                    case 1 -> {
                        mensaje = "Usuario actualizado exitosamente";
                        JOptionPane.showMessageDialog(null, mensaje);
                        System.out.println(mensaje);
                    }
                    case 2 -> {
                        mensaje = "Usuario eliminado exitosamente";
                        JOptionPane.showMessageDialog(null, mensaje);
                        System.out.println(mensaje);
                    }
                    case 3 -> {
                        mensaje = "Usuario agregado exitosamente";
                        JOptionPane.showMessageDialog(null, mensaje);
                        System.out.println(mensaje);
                    }

                    case 4 -> {
                        mensaje = "Listando a los usuarios";
                        JOptionPane.showMessageDialog(null, mensaje);
                        System.out.println(mensaje);
                    }
                }
            }
        } while (indice != 5);
            JOptionPane.showMessageDialog(null, "Haz salido con éxito!");
    }
}
