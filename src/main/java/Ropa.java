public class Ropa extends Producto {
    private String talla;
    private String material;

    public Ropa(String codigo, String nombre, double precio, int cantidad,
                String talla, String material) {
        // super llama al constructor de Producto.
        super(codigo, nombre, precio, cantidad);
        this.talla = talla;
        this.material = material;
    }

    // Redefine el metodo abstracto para mostrar detalles de la ropa.
    @Override
    public String obtenerDetalles() {
        return "Talla: " + talla + ", Material: " + material;
    }
}
