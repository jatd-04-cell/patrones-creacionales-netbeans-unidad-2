/**
 *
 * @author Jhon, Sebastian, Carolina
 */
public class AgregarStockCommand implements OperacionInventario {
    private Inventario inventario;
    private Producto producto;
    private int cantidad;

    public AgregarStockCommand(Inventario inventario, Producto producto, int cantidad) {
        this.inventario = inventario;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public void ejecutar() {
        inventario.agregarStock(producto, cantidad);
    }

    public void deshacer() {
        inventario.retirarStock(producto, cantidad);
    }
}
