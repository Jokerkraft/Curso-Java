package POOClasesAbstractas.Form;

import POOClasesAbstractas.Form.Validador.LargoValidador;
import POOClasesAbstractas.Form.Validador.Mensaje.MensajeFormateable;
import POOClasesAbstractas.Form.Validador.Validador;

import java.util.ArrayList;
import java.util.List;

public abstract class ElementoForm {

    protected String valor;
    protected String nombre;

    private List<Validador> validadores;
    private List<String> errores;

    public ElementoForm(String nombre) {
        this.nombre = nombre;
        this.validadores = new ArrayList<>();
        this.errores = new ArrayList<>();
    }

    public ElementoForm addValidador(Validador validador) {
        this.validadores.add(validador);
        return this;
    }

    public List<String> getErrores() {
        return errores;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean esValido(){
        for (Validador v: validadores) {
            if (!v.esValido((this.valor))) {
                if (v instanceof MensajeFormateable) {
                    this.errores.add(((MensajeFormateable) v).getMensajeFormateado(nombre));
                } else {
                    this.errores.add(String.format(v.getMensaje(), nombre));
                }
            }
        }
        return this.errores.isEmpty();
    }

    public abstract String dibujarHtml();
}
