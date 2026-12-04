public class Circulo extends Figura {
    private double radio;

    public Circulo() {
        super();
    }

    public Circulo(String color, double radio) {
        super(color);
        setRadio(radio);
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        if (radio > 0) {
            this.radio = radio;
        } else {
            System.out.println("El radio debe ser mayor que cero.");
        }
    }

    @Override
    public void calcularArea() {
        System.out.println("Área del círculo: " + (Math.PI * radio * radio));
    }

    @Override
    public void calcularPerimetro() {
        System.out.println("Perímetro del círculo: " + (2 * Math.PI * radio));
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Radio: " + radio);
    }
}