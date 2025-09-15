import java.util.Stack;

public class MainStack {
    public static void main(String[] args) {
        Stack<Accion> pila = new Stack<>();

        pila.push(new Accion("Escribir título", 1));
        pila.push(new Accion("Escribir párrafo", 2));
        pila.push(new Accion("Borrar párrafo", 3));

        System.out.println("Acciones : " + pila);

        System.out.println("\nDeshaciendo la última acción: " + pila.pop());
        System.out.println("Siguiente acción en deshacer: " + pila.peek());
        System.out.println("Las acciones restantes: " + pila);
    }
}

class Accion {
    String accion;
    int id;

    public Accion(String accion, int id) {
        this.accion = accion;
        this.id = id;
    }

    @Override
    public String toString() {
        return id + " --------- " + accion;
    }
}
