package Modelos;
public class Profesor extends Persona {
    private double salario;
    private String departamento;
    
    public Profesor() {
    }
    public Profesor(String nombre, int edad, String cedula, double salario, String departamento) {
        super(nombre, edad, cedula);
        this.salario = salario;
        this.departamento = departamento;
    }
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }
    public String getDepartamento() {
        return departamento;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    public void dictarClase(){
        System.out.println(getNombre() + " está dictando una clase en el departamento de " + departamento + ".");
    }
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Salario: " + salario);
        System.out.println("Departamento: " + departamento);
    }
}
