import java.util.*;

// Clase Estudiante
class Estudiante implements Comparable<Estudiante> {
    String carne;
    String nombre;
    int prioridad;
    int cantidadSolicitudes;

    public Estudiante(String carne, String nombre, int prioridad, int cantidadSolicitudes) {
        this.carne = carne;
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.cantidadSolicitudes = cantidadSolicitudes;
    }

    // Ordenar por prioridad (menor número = mayor prioridad)
    @Override
    public int compareTo(Estudiante otro) {
        return Integer.compare(this.prioridad, otro.prioridad);
    }

    @Override
    public String toString() {
        return carne + " - " + nombre + " - Prioridad: " + prioridad;
    }
}

// Nodo BST
class Nodo {
    String carne;
    Nodo izquierda;
    Nodo derecha;

    public Nodo(String carne) {
        this.carne = carne;
    }
}

// Árbol BST
class BST {
    Nodo raiz;

    public void insertar(String carne) {
        raiz = insertarRec(raiz, carne);
    }

    private Nodo insertarRec(Nodo actual, String carne) {
        if (actual == null) {
            return new Nodo(carne);
        }

        if (carne.compareTo(actual.carne) < 0) {
            actual.izquierda = insertarRec(actual.izquierda, carne);
        } else if (carne.compareTo(actual.carne) > 0) {
            actual.derecha = insertarRec(actual.derecha, carne);
        }

        return actual;
    }

    public void inorder() {
        inorderRec(raiz);
    }

    private void inorderRec(Nodo actual) {
        if (actual != null) {
            inorderRec(actual.izquierda);
            System.out.println(actual.carne);
            inorderRec(actual.derecha);
        }
    }
}

// Main
public class SistemaAtencion {

    public static void main(String[] args) {

        // 1. HashMap
        HashMap<String, Estudiante> estudiantes = new HashMap<>();

        // 2. PriorityQueue
        PriorityQueue<Estudiante> cola = new PriorityQueue<>();

        // 3. BST
        BST arbol = new BST();

        // Registrar estudiantes
        Estudiante e1 = new Estudiante("2024001", "Ana", 2, 3);
        Estudiante e2 = new Estudiante("2024002", "Luis", 1, 1);
        Estudiante e3 = new Estudiante("2024003", "Maria", 3, 2);

        estudiantes.put(e1.carne, e1);
        estudiantes.put(e2.carne, e2);
        estudiantes.put(e3.carne, e3);

        // Agregar a PriorityQueue
        cola.add(e1);
        cola.add(e2);
        cola.add(e3);

        // Mostrar orden de atención
        System.out.println("Orden de atención:");

        while (!cola.isEmpty()) {
            Estudiante atendido = cola.poll();

            System.out.println(atendido);

            // Insertar carné en BST
            arbol.insertar(atendido.carne);
        }

        // Mostrar inorder BST
        System.out.println("\nRecorrido inorder del BST:");
        arbol.inorder();

        // Complejidades
        System.out.println("\nComplejidades Big O:");
        System.out.println("Insertar en HashMap: O(1)");
        System.out.println("Buscar en HashMap: O(1)");
        System.out.println("Insertar en PriorityQueue: O(log n)");
        System.out.println("Extraer de PriorityQueue: O(log n)");
        System.out.println("Insertar en BST: O(log n) promedio");
    }
}