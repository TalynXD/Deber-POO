package Principio_D;

public class RegistroEstudiante {

    private IGuardar guardar;

    public RegistroEstudiante(IGuardar guardar) {
        this.guardar = guardar;
    }

    public void registrar(Estudiante estudiante){

        guardar.guardar(estudiante.getNombre());

    }

}