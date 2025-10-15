// src/Main.java
public class Main {
    public static void main(String[] args) {
        Nodo n1 = new Nodo(10);
        Nodo n2 = new Nodo(20);
        Nodo n3 = new Nodo(30);

        n1.siguiente = n2;
        n2.siguiente = n3;

        int total = Nodo.contarNodos(n1);
        System.out.println("Total de nodos: " + total);

        int numeroBuscado = 20;
        if (Nodo.buscar(n1, numeroBuscado)) {
            System.out.println("El número " + numeroBuscado + " se encontró en la lista.");
        } else {
            System.out.println("El número " + numeroBuscado + " no se encontró en la lista.");
        }
    }
}