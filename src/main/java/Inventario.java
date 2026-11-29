import java.util.ArrayList;

public class Inventario {
    // La lista de tipo Producto admite objetos de distintas clases derivadas.
    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
        System.out.println("Producto agregado correctamente.");
    }

    public void mostrarInventario() {
        System.out.println("\n===== INVENTARIO =====");
        for (Producto producto : productos) {
            // Polimorfismo: el comportamiento de detalles cambia según el objeto.
            producto.mostrarInformacion();
            System.out.println("--------------------");
        }
    }

    public double calcularValorTotal() {
        double total = 0;
        for (Producto producto : productos) {
            total += producto.calcularValorInventario();
        }
        return total;
    }
}
