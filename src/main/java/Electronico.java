public class Electronico extends Producto {
    private String marca;
    private int garantiaMeses;

    public Electronico(String codigo, String nombre, double precio, int cantidad,
                      String marca, int garantiaMeses) {
        // super reutiliza los atributos definidos en Producto.
        super(codigo, nombre, precio, cantidad);
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    // Redefine el metodo abstracto para mostrar detalles de electronicos.
    @Override
    public String obtenerDetalles() {
        return "Marca: " + marca + ", Garantia: " + garantiaMeses + " meses";
    }
}
