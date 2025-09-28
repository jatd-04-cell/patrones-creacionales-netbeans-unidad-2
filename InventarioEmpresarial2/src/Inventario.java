/**
 *
 * @author Jhon
 */
import java.util.HashMap;
import java.util.Map;

public class Inventario {
    private Map<Producto, Integer> stock = new HashMap<>();

    public void agregarStock(Producto producto, int cantidad) {
        stock.put(producto, stock.getOrDefault(producto, 0) + cantidad);
    }

    public void retirarStock(Producto producto, int cantidad) {
        stock.put(producto, stock.getOrDefault(producto, 0) - cantidad);
    }

    public int consultarStock(Producto producto) {
        return stock.getOrDefault(producto, 0);
    }
}