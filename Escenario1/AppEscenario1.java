public class AppEscenario1 {
    public static void main(String[] args) {
        ListaSimple<Integer> turnos = new ListaSimple<>();
        turnos.agregar(001);
        turnos.agregar(002);
        turnos.agregar(003);
        turnos.agregar(004);
        turnos.agregar(005);

        turnos.imprimirLista();
        turnos.atenderSiguiente();
        turnos.atenderSiguiente();
        turnos.imprimirLista();
    }
}
