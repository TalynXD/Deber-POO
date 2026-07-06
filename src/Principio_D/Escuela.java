package Principio_D;

import java.util.Scanner;

public class Escuela {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        Estudiante estudiante;
        int op;
        do {
            System.out.println("----- ESCUELA -----");
            System.out.println("1. Guardar en MySQL");
            System.out.println("2. Guardar en Archivo");
            System.out.println("3. Salir");
            System.out.print("Ingrese una opcion: ");
            op = sc.nextInt();
            sc.nextLine();
            System.out.print("Ingrese nombre del estudiante: ");
            String nombre = sc.nextLine();
            estudiante = new Estudiante(nombre);
            RegistroEstudiante registro;

            switch (op) {
                case 1:
                    registro = new RegistroEstudiante(new GuardarMysql());
                    registro.registrar(estudiante);
                    break;

                case 2:
                    registro = new RegistroEstudiante(new GuardarArchivo());
                    registro.registrar(estudiante);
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
