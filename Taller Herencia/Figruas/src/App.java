public class App {
    public static void main(String[] args) {
        // 1. Crear los tres objetos
        Figura figura = new Figura("Gris");
        Rectangulo rectangulo = new Rectangulo("Rojo", 5, 3);
        Circulo circulo = new Circulo("Azul", 2);

        // 2. Llamar area y perimetro en los tres
        System.out.println("--- Llamadas individuales ---");
        figura.calcularArea();
        figura.calcularPerimetro();
        rectangulo.calcularArea();
        rectangulo.calcularPerimetro();
        circulo.calcularArea();
        circulo.calcularPerimetro();

        // 3. Arreglo de Figura recorrido con for
        System.out.println("\n--- Recorriendo el arreglo ---");
        Figura[] figuras = {figura, rectangulo, circulo};

        for (int i = 0; i < figuras.length; i++) {
            figuras[i].mostrarInfo();
            figuras[i].calcularArea();
            figuras[i].calcularPerimetro();
            System.out.println();
        }
    }
}