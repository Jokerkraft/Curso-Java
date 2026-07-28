package Herencia;

public class Empleado extends Persona{
    private double remuneracion;
    private int empleadoId;

    public Empleado(String nombre, String apellido, String numeroFiscal, String direccion, double renumeracion, int empleadoId){
        super(nombre, apellido, numeroFiscal, direccion);
        this.remuneracion = renumeracion;
        this.empleadoId = empleadoId;
    }

    public double getRemuneracion() {
        return remuneracion;
    }

    public int getEmpleadoId() {
        return empleadoId;
    }

    public void aumentarRenumeracion(int porcentaje){
        if (porcentaje > 0) {
            this.remuneracion += this.remuneracion + (porcentaje / 100.0);
        }
    }

    public String toString(){
        return super.toString() +
                "\nID empleado :" + empleadoId +
                "\nRenumeración: $" + remuneracion;
    }
}
