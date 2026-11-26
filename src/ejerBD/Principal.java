package ejerBD;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;

        Leer leer = new Leer();
        Insertar insertar = new Insertar();
        Modificar modificar = new Modificar();
        Eliminar eliminar = new Eliminar();

        do {
            System.out.println("*********************************");
            System.out.println("*     GESTION DE ALUMNOS        *");
            System.out.println("*********************************");
            System.out.println("[1] Listar alumnos");
            System.out.println("[2] Cargar nuevo alumno");
            System.out.println("[3] Editar datos de un alumno");
            System.out.println("[4] Borrar alumno");
            System.out.println("[5] Salir del sistema");
            System.out.println("---------------------------------");
            System.out.print("Ingrese una opcion: ");

            try {
                opcion = entrada.nextInt();
            } catch (Exception e) {
                entrada.nextLine();
                System.out.println("Debe ingresar un numero.\n");
                continue;
            }

            switch (opcion) {
                case 1:
                    leer.leerTabla();
                    break;
                case 2:
                    insertar.ins();
                    break;
                case 3:
                    modificar.mod();
                    break;
                case 4:
                    eliminar.eli();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema... Hasta luego!");
                    break;
                default:
                    System.out.println("La opcion ingresada no existe, intente de nuevo.\n");
            }
        } while (opcion != 5);
    }
}
