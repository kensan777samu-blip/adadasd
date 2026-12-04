import Modelos.Persona;
import Modelos.Profesor;
import Modelos.Estudiante;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        Persona p1 = new Persona("Juan", 30, "123456789");
        Profesor prof1 = new Profesor("Dr. Smith", 45, "987654321", 5000.0, "Matemáticas");
        Estudiante est1 = new Estudiante("Ana", 20, "456789123", "2023001", 3.5);
        p1.mostrarInfo();
        System.out.println();
        prof1.mostrarInfo();
        est1.mostrarInfo();
        System.out.println();
        p1.saludar();
        prof1.saludar();
        est1.saludar();
        System.out.println();
        ArrayList<Persona> personas = new ArrayList<>(); //Creando una lista de personas, en vez de hacer un array de tamaño fijo, se puede agregar cualquier cantidad de personas.(Como para dejar mas lindo el codigo :3)
        personas.add(p1);
        personas.add(prof1);
        personas.add(est1);
        for (Persona persona : personas) { //Usando for each para recorrer la lista de personas 
            persona.mostrarInfo();
            System.out.println();
        }

    }
}
