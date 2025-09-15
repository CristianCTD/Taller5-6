// Archivo: TestPersona.java
package personas;

public class TestPersona {
    public static void main(String[] args) {
        Persona p = new Persona("Carlos", 25);

        // Acceso permitido porque edad es default (mismo paquete)
        System.out.println("Edad: " + p.edad);

        // No se puede acceder directamente a nombre porque es private
        // System.out.println(p.nombre); ❌ Error de compilación

        // Acceso correcto a nombre mediante métodos get/set
        System.out.println("Nombre: " + p.getNombre());
    }
}
