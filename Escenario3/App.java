public class App {
    public static void main(String[] args) {
        ListaSimpleCircular lista = new ListaSimpleCircular();

        Cancion cancion1 = new Cancion("Bohemian Rhapsody", "Queen", 354);
        Cancion cancion2 = new Cancion("Imagine", "John Lennon", 183);
        Cancion cancion3 = new Cancion("Hotel California", "Eagles", 391);

        lista.agregar(cancion1);
        lista.agregar(cancion2);
        lista.agregar(cancion3);

        System.out.println("Lista de canciones:");
        lista.imprimirLista();

        System.out.println("\nReproduciendo canciones:");
        for (int i = 0; i < 5; i++) {
            lista.reproducir();
            lista.avanzarSiguiente();
        }

        lista.avanzarSiguiente();

        System.out.println("\nEliminando 'Imagine':");
        lista.eliminar("Imagine");
        lista.imprimirLista();
    }
}
