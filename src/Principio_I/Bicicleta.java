package Principio_I;

public class Bicicleta implements IAlquiler{

    private String codigo;
    private String modelo;

    public Bicicleta() {
    }
    public Bicicleta(String codigo, String modelo) {
        this.codigo = codigo;
        this.modelo = modelo;
    }
    @Override
    public void alquilar() {
        System.out.println("Bicicleta alquilada.");
    }
    @Override
    public void devolver() {
        System.out.println("Bicicleta devuelta.");
    }
    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

}
