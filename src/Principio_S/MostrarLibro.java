
package Principio_S;


public class MostrarLibro {
    public void mostrarLibro(Libro libro) {

        System.out.println("---------------------------");
        System.out.println("Codigo : " + libro.getCodigo());
        System.out.println("Titulo : " + libro.getTitulo());
        System.out.println("Autor  : " + libro.getAutor());

    }
    
}
