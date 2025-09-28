/**
 *
 * @author Jhon
 */
import java.util.ArrayList;
import java.util.List;

public class ControladorInventario {

    private List<Categoria> categorias = new ArrayList<>();
    private Inventario inventario = new Inventario();
    private List<InventarioObserver> observadores = new ArrayList<>();

    // Crear nueva categoría
    public void crearCategoria(String nombre, String descripcion, List<Atributo> atributos) {
        Categoria categoria = new Categoria(nombre, descripcion, atributos);
        categorias.add(categoria);
        
    }

    // Crear producto dentro de una categoría
    public Producto crearProducto(String nombre, double precio, int cantidad, Categoria categoria, List<Atributo> atributos) {
        Producto producto = new Producto(nombre, precio, cantidad, categoria, atributos);
        inventario.agregarStock(producto, cantidad);
        notificar(producto);
        return producto;
    }

    // Clonar producto
    public Producto clonarProducto(Producto original) {
        Producto clon = original.clone();
        inventario.agregarStock(clon, clon.getCantidad());
        notificar(clon);
        return clon;
    }

    // Agregar stock
    public void agregarStock(Producto producto, int cantidad) {
        OperacionInventario comando = new AgregarStockCommand(inventario, producto, cantidad);
        comando.ejecutar();
        notificar(producto);
    }
    
    // Retirar stock
    public void retirarStock(Producto producto, int cantidad) {
        OperacionInventario comando = new RetirarStockCommand(inventario, producto, cantidad) {
            @Override
            public void ejecutar() {
                throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            }

            @Override
            public void deshacer() {
                throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            }
        };
        comando.ejecutar();
        notificar(producto);
    }

        // Consultar stock
    public int consultarStock(Producto producto) {
        return inventario.consultarStock(producto);
    }

    // Registrar observador
    public void registrarObservador(InventarioObserver obs) {
        observadores.add(obs);
    }

    // Notificar cambios
    private void notificar(Producto producto) {
        int nuevoStock = inventario.consultarStock(producto);
        for (InventarioObserver obs : observadores) {
            obs.actualizar(producto, nuevoStock);
        }
    }

    // Obtener lista de categorías
    public List<Categoria> getCategorias() {
        return categorias;
    }

    private static abstract class RetirarStockCommand implements OperacionInventario {

        public RetirarStockCommand(Inventario inventario, Producto producto, int cantidad) {
        }
    }
}
