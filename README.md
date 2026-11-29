# Sistema de Gestion de Inventarios

Proyecto de consola Java que demuestra herencia, abstraccion, interfaces y polimorfismo.

## Requisitos
- Java 17 o superior.
- Apache NetBeans (compatible con proyectos Maven).

## Abrir en NetBeans
1. Descomprime el proyecto.
2. En NetBeans selecciona File > Open Project.
3. Selecciona la carpeta `SistemaGestionInventarios` (donde está `pom.xml`).
4. Abre `Main.java` y ejecuta Run File, o ejecuta el proyecto.

## Clases
- `Inventariable`: interfaz con el contrato para calcular el valor de existencias.
- `Producto`: clase abstracta con atributos comunes y métodos compartidos.
- `Electronico`, `Alimento`, `Ropa`: clases derivadas que redefinen `obtenerDetalles()`.
- `Inventario`: administra una lista de objetos Producto.
- `Main`: crea productos, los registra, muestra información y calcula el valor.

## Resultado de prueba esperado
- Laptop: 5 unidades x $15,000 = $75,000.
- Leche: 20 unidades x $30 = $600.
- Playera: 10 unidades x $250 = $2,500.
- Valor total: $78,100.

## Diagrama de clases
```mermaid
classDiagram
    class Inventariable {
        <<interface>>
        +calcularValorInventario() double
    }
    class Producto {
        <<abstract>>
        -codigo : String
        -nombre : String
        -precio : double
        -cantidad : int
        +mostrarInformacion() void
        +calcularValorInventario() double
        +obtenerDetalles() String
    }
    class Electronico {
        -marca : String
        -garantiaMeses : int
        +obtenerDetalles() String
    }
    class Alimento {
        -fechaCaducidad : String
        +obtenerDetalles() String
    }
    class Ropa {
        -talla : String
        -material : String
        +obtenerDetalles() String
    }
    class Inventario {
        -productos : ArrayList
        +agregarProducto() void
        +mostrarInventario() void
        +calcularValorTotal() double
    }
    Inventariable <|.. Producto
    Producto <|-- Electronico
    Producto <|-- Alimento
    Producto <|-- Ropa
    Inventario o-- Producto
```

## Git: rama y commits
Desde una terminal en esta carpeta:
```bash
git init
git add .
git commit -m "Commit inicial del sistema de inventarios"
git branch desarrollo-inventario
git checkout desarrollo-inventario
```
Con el repositorio creado en GitHub:
```bash
git remote add origin https://github.com/TU-USUARIO/SistemaGestionInventarios.git
git push -u origin main
git push -u origin desarrollo-inventario
```
Si el repositorio remoto requiere que la rama `main` exista primero, empuja `main` antes de la rama de desarrollo.
