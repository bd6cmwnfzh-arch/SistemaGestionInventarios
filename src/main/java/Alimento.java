public class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String codigo, String nombre, double precio, int cantidad,
                    String fechaCaducidad) {
        // La clase derivada hereda los atributos comunes.
        super(codigo, nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    // Redefine el metodo abstracto para mostrar la caducidad.
    @Override
    public String obtenerDetalles() {
        return "Fecha de caducidad: " + fechaCaducidad;
    }
}
