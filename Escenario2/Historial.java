package Escenario2;

public class Historial {

    private Nodo primero;
    private Nodo actual;

    public Historial() {
        this.primero = null;
        this.actual = null;
    }

    public void visitarPagina(String pagina) {
        Nodo nodo = new Nodo(pagina);

        if (estaVacia()) {
            primero = nodo;
            actual = nodo;
        } else {
            if (actual.getSiguiente() != null) {
                eliminarSiguientes();
            }
            actual.setSiguiente(nodo);
            nodo.setAnterior(actual);
            actual = nodo;
        }

        imprimir("VISITANDO PAGINA: " + pagina);
    }

    public void irAtras() {
        if (estaVacia()) {
            throw new RuntimeException("Historial esta vacio");
        }
        if (actual.getAnterior() != null) {
            actual = actual.getAnterior();
            imprimir("VISITANDO PAGINA ANTERIOR: " + actual.getPagina());
        } else {
            throw new RuntimeException("No hay mas paginas anteriores");
        }
    }

    public void irAdelante() {
        if (estaVacia()) {
            throw new RuntimeException("Historial esta vacio");
        }
        if (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
            imprimir("VISITANDO PAGINA SIGUIENTE: " + actual.getPagina());
        } else {
            throw new RuntimeException("No hay mas paginas siguientes");
        }
    }

    public void mostrarHistorial() {
        if (estaVacia()) {
            throw new RuntimeException("Historial esta vacio");
        }
        Nodo aux = primero;
        while (aux != null) {
            imprimir("PAGINA: " + aux.getPagina());
            aux = aux.getSiguiente();
        }
    }

    public String obtenerPaginaActual() {
        if (estaVacia()) {
            throw new RuntimeException("Historial esta vacio");
        }
        return actual.getPagina();
    }

    private void eliminarSiguientes() {
        Nodo aux = actual.getSiguiente();

        while (aux != null) {
            Nodo temp = aux.getSiguiente();
            aux.setAnterior(null);
            aux.setSiguiente(null);
            aux = temp;
        }

        actual.setSiguiente(null);
    }

    private boolean estaVacia() {
        return primero == null;
    }

    private void imprimir(String mensaje) {
        System.out.println(mensaje);
    }
}
