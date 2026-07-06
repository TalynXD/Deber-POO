package Principio_O;

public class ViajeNacional implements IViaje {

    private double precio;

    public ViajeNacional(double precio) {
        this.precio = precio;
    }

    @Override
    public double calcularPrecio() {
        return precio;
    }

    @Override
    public String destino() {
        return "Viaje Nacional";
    }
}
