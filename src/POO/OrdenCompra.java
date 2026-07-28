package POO;

import java.util.Date;

public class OrdenCompra {
    private Integer identificador;
    private String descripcion;
    private Date fecha;
    private Cliente cliente;
    private Producto[] productos;

    // Atributos auxiliares para el control interno
    private static int ultimoId = 0;
    private int indiceProductos = 0;

    // Constructor que solo inicializa la descripción y gestiona el ID autoincremental
    public OrdenCompra(String descripcion) {
        this.descripcion = descripcion;
        this.identificador = ++ultimoId;
        this.productos = new Producto[4]; // Arreglo con tamaño fijo de 4 elementos
    }

    // Métodos Setter solicitados (Solo cliente y fecha)
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    // Métodos Getter para todos los atributos
    public Integer getIdentificador() {
        return identificador;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Producto[] getProductos() {
        return productos;
    }

    // Método para agregar productos de forma controlada
    public void addProducto(Producto producto) {
        if (indiceProductos < productos.length) {
            this.productos[indiceProductos] = producto;
            indiceProductos++;
        } else {
            System.out.println("El arreglo de productos ya está lleno para esta orden.");
        }
    }

    // Método que calcula el gran total sumando los precios de los productos agregados
    public int getGranTotal() {
        int total = 0;
        for (Producto p : productos) {
            if (p != null) { // Validación de seguridad por si no se llenaron los 4
                total += p.getPrecio();
            }
        }
        return total;
    }
}
