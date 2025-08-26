public class Main {
    public static void main(String[] args) {
        Vehiculo vehiculoBase = new Vehiculo();
        vehiculoBase.setMarca("Genérico");
        vehiculoBase.setAño(2020);
        vehiculoBase.setColor("Negro");

        Coche coche = new Coche();
        coche.setMarca("Toyota");
        coche.setAño(2022);
        coche.setColor("Rojo");

        Moto moto = new Moto();
        moto.setMarca("Honda");
        moto.setAño(2021);
        moto.setColor("Azul");

        vehiculoBase.mostrarInformacion();
        vehiculoBase.acelerar();

        coche.mostrarInformacion();
        coche.acelerar();

        moto.mostrarInformacion();
        moto.acelerar();
    }
}