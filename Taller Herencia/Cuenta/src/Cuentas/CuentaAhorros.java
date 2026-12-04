package Cuentas;

public class CuentaAhorros extends Cuenta {
    private double tasaInteres;
    private int retirosMes;

    public CuentaAhorros() {
        super();
    }

    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteres) {
        super(numeroCuenta, titular, saldo);
        this.tasaInteres = tasaInteres;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(double tasaInteres) {
        this.tasaInteres = tasaInteres;
    }

    public void aplicarInteres() {
        double interes = getSaldo() * tasaInteres / 100;
        depositar(interes);
        System.out.println("Interés aplicado: " + interes);
    }
    @Override 
    public void retirar(double cantidad){
        if(retirosMes < 3){
            super.retirar(cantidad);
            retirosMes++;
        } else {
            System.out.println("Se ha alcanzado el límite de retiros mensuales.");
        }
    }
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tasa de interés: " + tasaInteres);
        System.out.println("Retiros este mes: " + retirosMes);
    }
}
