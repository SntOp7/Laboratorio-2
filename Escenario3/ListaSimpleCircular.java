import java.util.Iterator;

public class ListaSimpleCircular implements Iterable<Cancion> {

    private Nodo nodoPrimero;
    private Nodo nodoUltimo;
    private int tamanio;

    public ListaSimpleCircular() {
        nodoPrimero = null;
        nodoUltimo = null;
        tamanio = 0;
    }

    public void agregar(Cancion valorNodo) {
        Nodo nuevoNodo = new Nodo(valorNodo);

        if (estaVacia()) {
            nodoPrimero = nodoUltimo = nuevoNodo;
            nuevoNodo.setSiguienteNodo(nodoPrimero);
        } else {
            nodoUltimo.setSiguienteNodo(nuevoNodo);
            nuevoNodo.setSiguienteNodo(nodoPrimero);
            nodoUltimo = nuevoNodo;
        }
        tamanio++;
    }

    public void reproducir() {
        if (estaVacia()) {
            throw new RuntimeException("La lista está vacía");
        }
        System.out.println("Reproduciendo: " + nodoPrimero.getValorNodo());
    }

    public void avanzarSiguiente() {
        if (estaVacia()) {
            throw new RuntimeException("La lista está vacía");
        }

        nodoPrimero = nodoPrimero.getSiguienteNodo();
        nodoUltimo = nodoUltimo.getSiguienteNodo();

        System.out.println("Reproduciendo: " + nodoPrimero.getValorNodo());
    }

    public boolean estaVacia() {
        return nodoPrimero == null;
    }

    public void imprimirLista() {
        if (estaVacia()) {
            System.out.println("Lista vacía");
            return;
        }

        Nodo aux = nodoPrimero;

        do {
            System.out.print(aux.getValorNodo() + " -> ");
            aux = aux.getSiguienteNodo();
        } while (aux != nodoPrimero);

        System.out.println("(vuelve al inicio)");
    }

    public void eliminar(String nombre) {
        if (estaVacia()) {
            throw new RuntimeException("Lista vacía");
        }

        Nodo actual = nodoPrimero;
        Nodo previo = nodoUltimo;
        boolean encontrado = false;

        do {
            if (actual.getValorNodo().getNombre().equals(nombre)) {
                encontrado = true;
                break;
            }
            previo = actual;
            actual = actual.getSiguienteNodo();
        } while (actual != nodoPrimero);

        if (!encontrado) {
            throw new RuntimeException("La canción no existe");
        }

        if (nodoPrimero == nodoUltimo) {
            nodoPrimero = nodoUltimo = null;
        }
        else if (actual == nodoPrimero) {
            nodoPrimero = nodoPrimero.getSiguienteNodo();
            nodoUltimo.setSiguienteNodo(nodoPrimero);
        }
        else if (actual == nodoUltimo) {
            nodoUltimo = previo;
            nodoUltimo.setSiguienteNodo(nodoPrimero);
        }
        else {
            previo.setSiguienteNodo(actual.getSiguienteNodo());
        }

        tamanio--;
    }

    @Override
    public Iterator<Cancion> iterator() {
        return new IteradorListaSimple();
    }

    protected class IteradorListaSimple implements Iterator<Cancion> {

        private Nodo actual = nodoPrimero;
        private int contador = 0;

        @Override
        public boolean hasNext() {
            return contador < tamanio;
        }

        @Override
        public Cancion next() {
            Cancion valor = actual.getValorNodo();
            actual = actual.getSiguienteNodo();
            contador++;
            return valor;
        }
    }

    public int getTamanio() {
        return tamanio;
    }

    public Nodo getNodoPrimero() {
        return nodoPrimero;
    }
}