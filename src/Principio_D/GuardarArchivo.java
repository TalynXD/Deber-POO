package Principio_D;

public class GuardarArchivo implements IGuardar{

    @Override
    public void guardar(String nombre) {

        System.out.println("Estudiante guardado en Archivo: " + nombre);

    }

}