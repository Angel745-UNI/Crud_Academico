import java.io.*;
import java.util.Scanner;

public class Main {
    private static final String ARCHIVO = "videojuegos.txt";

    public static void crearVideojuego(Scanner sc) {
        System.out.println("\n--- AÑADIR VIDEOJUEGO ---");
        System.out.print("Nombre del videojuego: "); String nombre = sc.nextLine();
        System.out.print("Género: "); String genero = sc.nextLine();
        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(ARCHIVO, true)))) {
            out.println(nombre + "," + genero);
            System.out.println("¡Videojuego guardado con éxito!");
        } catch (IOException e) { System.out.println("Error."); }
    }

    // NUEVA FUNCIÓN AÑADIDA MANUALMENTE
    public static boolean listarVideojuegos() {
        System.out.println("\n--- LISTA DE VIDEOJUEGOS REGISTRADOS ---");
        File archivo = new File(ARCHIVO);
        if (!archivo.exists() || archivo.length() == 0) {
            System.out.println("No hay registros en el sistema.");
            return false;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea; int i = 1;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                System.out.println(i + ". " + datos[0] + " - Género: " + datos[1]);
                i++;
            }
        } catch (IOException e) { System.out.println("Error al leer."); }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== SISTEMA CRUD VIDEOJUEGOS ===");
            System.out.println("1. Registrar Videojuego (Create)");
            System.out.println("2. Ver Lista de Videojuegos (Read)");
            System.out.println("5. Salir");
            System.out.print("Selecciona una opción: "); String opcion = sc.nextLine();

            if (opcion.equals("1")) crearVideojuego(sc);
            else if (opcion.equals("2")) listarVideojuegos();
            else if (opcion.equals("5")) { System.out.println("¡Saliendo!"); break; }
            else System.out.println("Opción no válida.");
        }
    }
}