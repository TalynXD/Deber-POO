package Principio_O;

public class MostrarViaje {

    public void mostrar(IViaje viaje) {

        System.out.println("------------------------");
        System.out.println("Destino: " + viaje.destino());
        System.out.println("Precio: $" + viaje.calcularPrecio());

    }

}
