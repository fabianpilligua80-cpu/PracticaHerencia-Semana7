import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Persona> listaPersonas = new ArrayList<>();
        int opcion = -1;

        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Registrar docente");
            System.out.println("3. Mostrar todos");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                sc.nextLine(); // limpiar buffer
            } else {
                System.out.println("Error: ingresa un numero valido.");
                sc.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del estudiante: ");
                    String nomEst = sc.nextLine();

                    int edadEst = leerEdadValida(sc);

                    System.out.print("Matricula: ");
                    String matricula = sc.nextLine();

                    listaPersonas.add(new Estudiante(nomEst, edadEst, matricula));
                    System.out.println("Estudiante registrado con exito.");
                    break;

                case 2:
                    System.out.print("Nombre del docente: ");
                    String nomDoc = sc.nextLine();

                    int edadDoc = leerEdadValida(sc);

                    System.out.print("Area: ");
                    String area = sc.nextLine();

                    listaPersonas.add(new Docente(nomDoc, edadDoc, area));
                    System.out.println("Docente registrado con exito.");
                    break;

                case 3:
                    System.out.println("\n--- LISTA DE PERSONAS ---");
                    if (listaPersonas.isEmpty()) {
                        System.out.println("No hay personas registradas todavia.");
                    } else {
                        for (Persona p : listaPersonas) {
                            p.mostrarInformacion();
                        }
                        System.out.println("Total de personas registradas: " + listaPersonas.size());
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intenta de nuevo.");
            }

        } while (opcion != 0);

        sc.close();
    }

    // Metodo auxiliar para validar que la edad sea mayor que 0
    private static int leerEdadValida(Scanner sc) {
        int edad = 0;
        while (edad <= 0) {
            System.out.print("Edad: ");
            if (sc.hasNextInt()) {
                edad = sc.nextInt();
                sc.nextLine();
                if (edad <= 0) {
                    System.out.println("La edad debe ser mayor que 0. Intenta otra vez.");
                }
            } else {
                System.out.println("Ingresa un numero entero valido.");
                sc.nextLine();
            }
        }
        return edad;
    }
}