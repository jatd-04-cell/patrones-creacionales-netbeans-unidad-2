/**
 *
 * @author Jhon
 */
import java.util.List;

public class Producto implements Cloneable {
    private String nombre;
    private double precio;
    private int cantidad;
    private Categoria categoria;
    private List<Atributo> atributos;

    Producto(String nombre, double precio, int cantidad, Categoria categoria, List<Atributo> atributos) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public Producto clone() {
        try {
            Producto clon = (Producto) super.clone();
            // Clonación profunda de atributos
            return clon;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    String getNombre() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    int getCantidad() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}