import java.io.*;
import java.util.Scanner;

public class Main {
    private static final String ARCHIVO = "videojuegos.txt";

    public static void crearVideojuego(Scanner sc) {
        System.out.println("\n--- AÑADIR VIDEOJUEGO ---");
        System.out.print("Nombre: "); String nombre = sc.nextLine();
        System.out.print("Género: "); String genero = sc.nextLine();

        try (FileWriter fw = new FileWriter(ARCHIVO, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(nombre + "," + genero);
            System.out.println("¡Guardado con éxito!");
        } catch (IOException e) {
            System.out.println("Error al guardar.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== CRUD VIDEOJUEGOS ===");
            System.out.println("1. Añadir (Create)");
            System.out.println("5. Salir");
            System.out.print("Opción: "); String opcion = sc.nextLine();

            if (opcion.equals("1")) crearVideojuego(sc);
            else if (opcion.equals("5")) { System.out.println("¡Adiós!"); break; }
            else System.out.println("Opción no válida.");
        }
    }
}