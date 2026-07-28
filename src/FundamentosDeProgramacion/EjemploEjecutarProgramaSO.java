package FundamentosDeProgramacion;

public class EjemploEjecutarProgramaSO {
    public static void main(String[] args) {

        Runtime rt = Runtime.getRuntime();
        Process proceso = null;

        String osName = System.getProperty("os.name").toLowerCase();

        try {
            if (osName.startsWith("win")) {
                proceso = rt.exec("notepad");
            } else if (osName.startsWith("mac")) {
                proceso = rt.exec("textedit");
            } else if (osName.contains("nux") || osName.contains("nix")) {
                proceso = rt.exec("gedit");
            } else {
                proceso = rt.exec("gedit");
            }

            if (proceso != null) {
                proceso.waitFor();
            }

        } catch (Exception e) {
            System.err.println("El comando es desconocido o falló: " + e.getMessage());
            System.exit(1);
        }

        System.out.println("Se ha cerrado el editor");
        System.exit(0);
    }
}