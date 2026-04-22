public class CuentaBancaria {

    // private: ninguna clase externa puede leer/escribir directamente
    private String numeroCuenta;
    private double saldo;

    public CuentaBancaria(String numero, double saldoInicial) {
        this.numeroCuenta = numero;
        this.saldo = saldoInicial;
    }

    /** Solo lectura: expone el saldo sin permitir modificarlo. */
    public double getSaldo() {
        return saldo;
    }

    /** Valida el monto antes de modificar el estado interno. */
    public void depositar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: el monto debe ser positivo.");
            return;
        }
        saldo += monto;
        System.out.println("Depósito exitoso. Saldo: " + saldo);
    }
}