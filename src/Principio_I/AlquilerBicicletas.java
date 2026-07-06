package Principio_I;

import java.util.ArrayList;
import java.util.Scanner;

public class AlquilerBicicletas {

    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Bicicleta> bicicletas = new ArrayList<>();
        Mostrar mostrar = new Mostrar();
        Tecnico tecnico = new Tecnico();
        Bicicleta bicicleta = null;
        int op;

        do {

            System.out.println("----- ALQUILER DE BICICLETAS -----");
            System.out.println("1. Registrar Bicicleta");
            System.out.println("2. Alquilar Bicicleta");
            System.out.println("3. Reparar Bicicleta");
            System.out.println("4. Mostrar Bicicletas");
            System.out.println("5. Salir");
            System.out.print("Ingrese una opcion: ");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    bicicleta = new Bicicleta();
                    System.out.print("Ingrese el codigo: ");
                    bicicleta.setCodigo(sc.nextLine());
                    System.out.print("Ingrese el modelo: ");
                    bicicleta.setModelo(sc.nextLine());
                    bicicletas.add(bicicleta);
                    break;

                case 2:
                    if (!bicicletas.isEmpty()) {

                        bicicletas.get(0).alquilar();
                    }
                    break;

                case 3:
                    tecnico.reparar();
                    break;

                case 4:
                    for (Bicicleta b : bicicletas) {
                        mostrar.mostrar(b);
                    }
                    break;
                    
                case 5:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }
        } while (op != 5);
    }
}
