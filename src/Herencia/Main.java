package Herencia;

public class Main {
    public static void main(String[] args) {

        Gerente gerente = new Gerente(
                "Carlos",
                "Cabrera",
                "CAMC-MENC33921",
                "Av.Cuauthemoc blanco #2431",
                25000.0,
                8012,
                62000.0);

        System.out.println("=========DATOS INICIALES DEL GERENTE===========");
        System.out.println(gerente);
        System.out.println("===============================================");

        gerente.setPresupuesto(18000.0);
        gerente.aumentarRenumeracion(15);

        System.out.println("=========DATOS ACTUALIZADOS DEL GERENTE===========\"");
        System.out.println(gerente);
    }
}
