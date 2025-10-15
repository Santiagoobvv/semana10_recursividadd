// src/Nodo.java
public class Nodo {
    int valor;
    Nodo siguiente;

    public Nodo(int valor) {
        this.valor = valor;
        this.siguiente = null;
    }

    // Método recursivo para contar nodos
    public static int contarNodos(Nodo n) {
        if (n == null) return 0;
        return 1 + contarNodos(n.siguiente);
    }

    // Método recursivo para buscar un número
    public static boolean buscar(Nodo n, int numero) {
        if (n == null) return false;
        if (n.valor == numero) return true;
        return buscar(n.siguiente, numero);
    }
}
