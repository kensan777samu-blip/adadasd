package Cuentas;

public class CuentaCorriente extends Cuenta {
    private double sobregiro;

    public CuentaCorriente() {
        super();
        this.sobregiro = 0;
    }

    
    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double sobregiro) {
        super(numeroCuenta, titular, saldo);
        this.sobregiro = sobregiro;
    }
  public void setSobregiro(double sobregiro) {
    this.sobregiro = sobregiro;
}
    @Override
    public void retirar(double cantidad) {
    if (cantidad > 0 && cantidad <= getSaldo() + sobregiro) {
        setSaldo(getSaldo() - cantidad);
    } else {
        System.out.println("Excede el limite permitido (saldo + sobregiro).");
    }
    }
    @Override 
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Sobregiro: " + sobregiro);
    }

} 
