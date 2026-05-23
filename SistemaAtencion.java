import java.util.HashMap;
import java.util.PriorityQueue;

public class SistemaAtencion {

    public static void main(String[] args) {

        HashMap<String, Estudiante> estudiantes = new HashMap<>();

        PriorityQueue<Estudiante> cola = new PriorityQueue<>();

        BST arbol = new BST();

        Estudiante e1 = new Estudiante("2024001", "Ana", 2, 3);
        Estudiante e2 = new Estudiante("2024002", "Luis", 1, 1);
        Estudiante e3 = new Estudiante("2024003", "Maria", 3, 2);

        estudiantes.put(e1.carne, e1);
        estudiantes.put(e2.carne, e2);
        estudiantes.put(e3.carne, e3);

        cola.add(e1);
        cola.add(e2);
        cola.add(e3);

        System.out.println("===== ORDEN DE ATENCIÓN =====");

        while (!cola.isEmpty()) {

            Estudiante atendido = cola.poll();

            System.out.println(atendido);

            arbol.insertar(atendido.carne);
        }

        System.out.println("\n===== RECORRIDO INORDER BST =====");

        arbol.inorder();
    }
}