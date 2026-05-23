public class Estudiante implements Comparable<Estudiante> {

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

    @Override
    public int compareTo(Estudiante otro) {
        return Integer.compare(this.prioridad, otro.prioridad);
    }

    @Override
    public String toString() {
        return "Carné: " + carne +
               " | Nombre: " + nombre +
               " | Prioridad: " + prioridad;
    }
}