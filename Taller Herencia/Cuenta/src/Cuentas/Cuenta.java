package Cuentas;
public class Cuenta{
 private String numeroCuenta;
 private String titular;
 private double saldo;

 public Cuenta(){
 }

 public Cuenta(String numeroCuenta, String titular, double saldo){
    this.numeroCuenta = numeroCuenta;
    this.titular = titular;
    this.saldo = saldo;
     }
    
public String getNumeroCuenta() {
    return numeroCuenta;
}
 public void setNumeroCuenta(String numeroCuenta) {
    this.numeroCuenta = numeroCuenta; }
    public String getTitular() {
    return titular;
    }
    public void setTitular(String titular) {
    this.titular = titular;
    }
    
public double getSaldo() {
    return saldo;
    }
    public void setSaldo(double saldo) {
    if (saldo < 0) {
        System.out.println("El saldo no puede ser negativo.");
        this.saldo = 0;
    } else {
        this.saldo = saldo;
            }
        }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("La cantidad a depositar debe ser positiva.");
        }
    }
    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= getSaldo()) {
            setSaldo(getSaldo() - cantidad);
            System.out.println("Retiro exitoso. Nuevo saldo: " + getSaldo());
        } else {
            System.out.println("Cantidad inválida o saldo insuficiente.");
        }
    }
    public void mostrarInfo() {
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
    }
}
