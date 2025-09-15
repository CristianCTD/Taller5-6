// Archivo: TestVehiculo.java
package pruebas;

import vehiculos.Moto;

public class TestVehiculo {
    public static void main(String[] args) {
        // Corregido: Usar el constructor correcto y el método correcto
        Moto m = new Moto("Deportiva", "Yamaha", 600);
        m.mostrarDetalles();
    }
}