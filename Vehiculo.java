public class Vehiculo {
    private String marca;
    private int año;
    private String color;

    public Vehiculo() {}

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void mostrarInformacion() {
        System.out.println("Marca: " + marca + ", Año: " + año + ", Color: " + color);
    }

    public void acelerar() {
        System.out.println("El vehículo acelera de forma genérica.");
    }
}