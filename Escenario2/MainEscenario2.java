package Escenario2;

public class MainEscenario2 {
    public static void main(String[] args) {
        Historial historial = new Historial();

        historial.visitarPagina("Google");
        historial.visitarPagina("Facebook");
        historial.visitarPagina("Twitter");
        historial.visitarPagina("Instagram");
        historial.visitarPagina("Youtube");

        historial.irAtras();
        historial.irAtras();
        historial.irAtras();
        historial.irAdelante();

        historial.visitarPagina("Whatsapp");

        historial.mostrarHistorial();
        System.out.println(historial.obtenerPaginaActual());
    }
}
