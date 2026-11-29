public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        // Variables de tipo Producto almacenan objetos de clases derivadas.
        Producto producto1 = new Electronico(
                "E001", "Laptop", 15000, 5, "Lenovo", 24);
        Producto producto2 = new Alimento(
                "A001", "Leche", 30, 20, "15/12/2026");
        Producto producto3 = new Ropa(
                "R001", "Playera", 250, 10, "M", "Algodon");

        inventario.agregarProducto(producto1);
        inventario.agregarProducto(producto2);
        inventario.agregarProducto(producto3);

        inventario.mostrarInventario();

        System.out.printf("%nValor total del inventario: $%.2f%n",
                inventario.calcularValorTotal());
    }
}
