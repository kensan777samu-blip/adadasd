import Cuentas.CuentaAhorros;
import Cuentas.CuentaCorriente;

public class App {
    public static void main(String[] args){
        CuentaCorriente cuentaCorriente = new CuentaCorriente("67890", "Maria Lopez", 500.0, 200.0);
        CuentaAhorros cuentaAhorros = new CuentaAhorros("12345", "Juan Perez", 1000.0, 2.5);
        cuentaCorriente.depositar(100000);
        cuentaAhorros.depositar(500000);
        for (int i = 0; i < 4; i++) {
            cuentaAhorros.retirar(100000);
        }
        cuentaAhorros.mostrarInfo();
        cuentaCorriente.retirar(100600);
        cuentaCorriente.retirar(500);
        cuentaAhorros.aplicarInteres();
        cuentaCorriente.mostrarInfo();
        cuentaAhorros.mostrarInfo();


    }
}
