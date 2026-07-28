package FundamentosDeProgramacion;

public class ProgramaManejoNombres {
    public static void main(String[] args) {
       String n1 = args[0];
       String n2 = args[1];
       String n3 = args[2];

       // Transformamos el primer nombre
        String tr1 = String.valueOf(n1.charAt(1)).toUpperCase() + "." + n1.substring(n1.length() - 2);

        // Transformamos el segundo nombre
        String tr2 = String.valueOf(n2.charAt(1)).toUpperCase() + "." + n2.substring(n2.length() - 2);

        // Transformamos el tercer nombre
        String tr3 = String.valueOf(n3.charAt(1)).toUpperCase() + "." + n3.substring(n3.length() - 2);

        // Unimos los nombres con guiones bajos e imprimimos
        String resultado = tr1 + "_" + tr2 + "_" + tr3;
        System.out.println(resultado);
    }
}
