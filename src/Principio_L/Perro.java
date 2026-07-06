
package Principio_L;


public class Perro extends Animal{

    public Perro() {
    }

    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public String hacerSonido() {
        return "Guau Guau";
    }

}