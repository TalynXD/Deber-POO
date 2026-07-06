package Principio_D;

public class GuardarMysql implements IGuardar{

    @Override
    public void guardar(String nombre) {

        System.out.println("Estudiante guardado en MySQL: " + nombre);

    }

}