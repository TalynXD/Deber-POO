package Principio_S;

import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {

    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        Libro libro = null;
        RegistrarLibro registrar = new RegistrarLibro();
        MostrarLibro mostrar = new MostrarLibro();
        ArrayList<Libro> libros = new ArrayList<>();
        int op;
        do {

            System.out.println("----- MENU BIBLIOTECA -----");
            System.out.println("1. Registrar Libro");
            System.out.println("2. Mostrar Libros");
            System.out.println("3. Salir");
            System.out.print("Ingrese una opcion: ");
            op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    libro = new Libro();
                    System.out.print("Ingrese el codigo: ");
                    libro.setCodigo(sc.nextLine());
                    System.out.print("Ingrese el titulo: ");
                    libro.setTitulo(sc.nextLine());
                    System.out.print("Ingrese el autor: ");
                    libro.setAutor(sc.nextLine());
                    registrar.registrar(libro);
                    libros.add(libro);
                    break;
                case 2:
                    for (Libro l : libros) {

                        mostrar.mostrarLibro(l);
                    }
                    break;
                case 3:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }
        } while (op != 3);
    }

}
