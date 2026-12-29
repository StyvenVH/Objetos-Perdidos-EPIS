package EPF;
import java.util.*;
import java.nio.file.*;
import java.io.IOException;
/** Control de objetos pendientes de devolución en la universidad. */
public class ObjetosPerdidos {
    private final ArrayList<String> objetos = new ArrayList<>();
    /** Evita descripciones vacías o repetidas. */
    String registrar(String nombre) {
        if (nombre.isBlank()) return "Descripción vacía";
        if (objetos.contains(nombre)) return "Ya registrado";
        objetos.add(nombre);
        return "Registrado";
    }
    /** Retira de la lista el objeto devuelto a su dueño. */
    String entregar(String nombre) {
        if (objetos.remove(nombre)) return "Entregado";
        return "No encontrado";
    }
    /** Recupera la lista, muestra el menú y guarda los cambios. */
    public static void main(String[] args) throws IOException {
        ObjetosPerdidos control = new ObjetosPerdidos();
        Path archivo = Path.of("objetos.txt");
        if (Files.exists(archivo)) control.objetos.addAll(Files.readAllLines(archivo));
        Scanner teclado = new Scanner(System.in);
        while (true) {
            System.out.println("1. Registrar  2. Buscar  3. Mostrar  4. Entregar  5. Salir");
            String opcion = teclado.nextLine().trim();
            if (opcion.equals("5")) break;
            if (opcion.equals("3")) {
                System.out.println("Pendientes: " + control.objetos);
            } else if (opcion.equals("1") || opcion.equals("2") || opcion.equals("4")) {
                System.out.print("Descripción: ");
                String nombre = teclado.nextLine().trim().toLowerCase();
                if (opcion.equals("1")) System.out.println(control.registrar(nombre));
                else if (opcion.equals("4")) System.out.println(control.entregar(nombre));
                else if (control.objetos.contains(nombre)) System.out.println("Encontrado");
                else System.out.println("No encontrado");
                if (!opcion.equals("2")) Files.write(archivo, control.objetos);
            } else {
                System.out.println("Opción inválida");
            }
        }
        teclado.close();
    }
}
