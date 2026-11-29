public abstract class Producto implements Inventariable {
    // Atributos comunes heredados por los productos derivados.
    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int cantidad;

    public Producto(String codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Muestra la informacion general; los detalles dependen del tipo de producto.
    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.printf("Precio: $%.2f%n", precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.printf("Valor total: $%.2f%n", calcularValorInventario());
        System.out.println("Detalles: " + obtenerDetalles());
    }

    // Calcula el valor de las existencias de este producto.
    @Override
    public double calcularValorInventario() {
        return precio * cantidad;
    }

    // Cada clase derivada proporciona sus propios detalles.
    public abstract String obtenerDetalles();
}
