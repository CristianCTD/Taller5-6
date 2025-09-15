// Archivo: TestVehiculo.java (en otro paquete)
package pruebas;

import vehiculos.Moto;

public class TestVehiculo2 {
    public static void main(String[] args) {
        Moto m = new Moto("Deportiva", "Yamaha", 600);

        // Esto funciona porque mostrarDetalles() es protected
        // y Moto es una subclase de Vehiculo
        m.mostrarDetalles();

        // ❌ Error: No se puede acceder a m.tipo o m.marca directamente
        // System.out.println(m.tipo); 
        // System.out.println(m.marca);
    }
}
