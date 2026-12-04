package Modelos;
public class Persona {
    private String nombre;
    private int edad;
    private String cedula;

    public Persona(){
    }
    public Persona(String nombre, int edad, String cedula){
        this.nombre = nombre;
        this.edad = edad;
        this.cedula = cedula;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public String getCedula() {
        return cedula;
    }
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    public void saludar(){
        System.out.println("Hola, soy " + nombre + " y tengo " + edad + " años.");
    }
    public void mostrarInfo(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Cédula: " + cedula);
    }
}