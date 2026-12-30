package EPF;
import java.util.ArrayList;
import java.util.Scanner;
public class ObjetosPerdidos {
    private final ArrayList<String> objetos = new ArrayList<>();

    String registrar(String nombre) {
        if (nombre.trim().isEmpty()) return "Descripción vacía";
        if (objetos.contains(nombre)) return "Ya registrado";
        objetos.add(nombre);
        return "Registrado";
    }

    String buscar(String nombre) {
        if (objetos.contains(nombre)) return "Encontrado";
        return "No encontrado";
    }

    String entregar(String nombre) {
        if (objetos.remove(nombre)) return "Entregado";
        return "No encontrado";
    }

    public static void main(String[] args) {
        ObjetosPerdidos control = new ObjetosPerdidos();
        Scanner teclado = new Scanner(System.in);
        while (true) {
            System.out.println("1. Registrar  2. Buscar  3. Mostrar  4. Entregar  5. Salir");
            System.out.print("Elige una opción: ");
            String opcion = teclado.nextLine().trim();
            if (opcion.equals("5")) break;
            if (opcion.equals("3")) {
                System.out.println("Pendientes: " + control.objetos);
            } else if (opcion.equals("1") || opcion.equals("2") || opcion.equals("4")) {
                System.out.print("Descripción: ");
                String nombre = teclado.nextLine().trim().toLowerCase();
                if (opcion.equals("1")) {
                    System.out.println(control.registrar(nombre));
                } else if (opcion.equals("2")) {
                    System.out.println(control.buscar(nombre));
                } else {
                    System.out.println(control.entregar(nombre));
                }
            } else {
                System.out.println("Opción inválida");
            }
        }
        teclado.close();
    }
}
