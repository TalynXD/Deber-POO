
package Principio_L;


public class MostrarAnimal {

    public void mostrar(Animal animal){

        System.out.println("-----------------------");
        System.out.println("Nombre: " + animal.getNombre());
        System.out.println("Sonido: " + animal.hacerSonido());

    }

}