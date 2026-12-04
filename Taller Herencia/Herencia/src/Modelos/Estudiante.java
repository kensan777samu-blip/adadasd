package Modelos;
public class Estudiante extends Persona {
    private String codigoEstudiantil;
    private double promedio;
    
    public Estudiante() {
        }
    
    public Estudiante(String nombre, int edad, String cedula, String codigoEstudiantil, double promedio) {
        super(nombre, edad, cedula);
        this.codigoEstudiantil = codigoEstudiantil;
        this.promedio = promedio;
    }
    public String getCodigoEstudiantil() {
        return codigoEstudiantil;
    }
    public void setCodigoEstudiantil(String codigoEstudiantil) {
        this.codigoEstudiantil = codigoEstudiantil;
    }
    public double getPromedio() {
        return promedio;
    }
    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }
    public void estudiar(){
        System.out.println( getNombre() + " está estudiando.");
    }
    @Override 
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Código Estudiantil: " + codigoEstudiantil);
        System.out.println("Promedio: " + promedio);
    }
}