package Principio_O;

import java.util.Scanner;

public class AgenciaViajes {

    public static void main(String[] args) {
        // TODO code application logic here
        
        
        Scanner sc = new Scanner(System.in);
        MostrarViaje mostrar = new MostrarViaje();
        int op;
        double precio;
        do {
            System.out.println("----- AGENCIA DE VIAJES -----");
            System.out.println("1. Viaje Nacional");
            System.out.println("2. Viaje Internacional");
            System.out.println("3. Salir");
            System.out.print("Ingrese una opcion: ");
            op = sc.nextInt();
            switch (op) {
                case 1:
                    System.out.print("Ingrese el precio: ");
                    precio = sc.nextDouble();
                    IViaje nacional = new ViajeNacional(precio);
                    mostrar.mostrar(nacional);
                    break;
                case 2:
                    System.out.print("Ingrese el precio: ");
                    precio = sc.nextDouble();
                    IViaje internacional = new ViajeInternacional(precio);
                    mostrar.mostrar(internacional);
                    break;

                case 3:
                    break;
                default:
                    System.out.println("Opcion incorrecta");
            }
        } while (op != 3);
    }

}
