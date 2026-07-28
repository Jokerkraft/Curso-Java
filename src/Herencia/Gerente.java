package Herencia;

public class Gerente extends Empleado{
    private double presupuesto;

    public Gerente(String nombre, String apellido, String numeroFiscal, String direccion, Double renumeracion, int empleadoId, Double presupuesto){
        super(nombre, apellido, numeroFiscal, direccion, renumeracion, empleadoId);
        this.presupuesto = presupuesto;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }

    public String toString(){
        return super.toString() +
                "\nPresupuesto Asignado: $" + presupuesto;
    }
}
