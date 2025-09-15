// Archivo: Producto.java
package productos;

// La clase tiene visibilidad 'default' (de paquete) porque no se especifica public/private/protected.
class Producto {
    String nombre;
    double precio;
    int stock;

    // Constructor con acceso de paquete (default)
    Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Método con acceso de paquete (default)
    void mostrarInfo() {
        System.out.println("Nombre: " + nombre +
                           ", Precio: " + precio +
                           ", Stock: " + stock);
    }
}
