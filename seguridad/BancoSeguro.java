package seguridad;

public class BancoSeguro {
    private double saldo;

    public BancoSeguro(double saldo) {
        this.saldo = saldo;
    }
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
        }
    }
    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
        } else {
            System.out.println("Fondos insuficientes o monto inválido.");
        }
    }

    public double getSaldo() {
        return saldo;
    }
}
