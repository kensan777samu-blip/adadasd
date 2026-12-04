public class Rectangulo extends Figura {
    private double base;
    private double altura;

    public Rectangulo() {
        super();
    }

    public Rectangulo(String color, double base, double altura) {
        super(color);
        setBase(base);     // usamos los setters para reutilizar la validación
        setAltura(altura);
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        if (base > 0) {
            this.base = base;
        } else {
            System.out.println("La base debe ser mayor que cero.");
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura > 0) {
            this.altura = altura;
        } else {
            System.out.println("La altura debe ser mayor que cero.");
        }
    }

    @Override
    public void calcularArea() {
        System.out.println("Área del rectángulo: " + (base * altura));
    }

    @Override
    public void calcularPerimetro() {
        System.out.println("Perímetro del rectángulo: " + (2 * (base + altura)));
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
    }
}