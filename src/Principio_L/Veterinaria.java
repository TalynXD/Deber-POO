package Principio_L;

import java.util.Scanner;

public class Veterinaria {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        MostrarAnimal mostrar = new MostrarAnimal();
        Animal animal = null;
        int op;
        String nombre;
        do {
            System.out.println("----- CLINICA VETERINARIA -----");
            System.out.println("1. Registrar Perro");
            System.out.println("2. Registrar Gato");
            System.out.println("3. Salir");
            System.out.print("Ingrese una opcion: ");

            op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1:
                    System.out.print("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    animal = new Perro(nombre);
                    mostrar.mostrar(animal);
                    break;

                case 2:
                    System.out.print("Ingrese el nombre: ");
                    nombre = sc.nextLine();
                    animal = new Gato(nombre);
                    mostrar.mostrar(animal);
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
