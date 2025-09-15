// Archivo: Moto.java
package vehiculos;

    class Moto extends Vehiculo {
    private int cilindrada;

    public Moto(String tipo, String marca, int cilindrada) {
        super(tipo, marca);
        this.cilindrada = cilindrada;
    }

    @Override
    // Se cambia a 'public' para que coincida con el método del padre y sea visible desde 'pruebas'.
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println("Cilindrada: " + cilindrada + "cc");
    }
}