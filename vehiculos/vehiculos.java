// Archivo: Vehiculo.java
package vehiculos;

class Vehiculo {
    String tipo; // default

    Vehiculo(String tipo) {
        this.tipo = tipo;
    }

    void mostrarInfo() {
        System.out.println("Tipo: " + tipo);
    }
}

// Archivo: Moto.java
package vehiculos;

class Moto extends Vehiculo {
    Moto(String tipo) {
        super(tipo);
    }
}
