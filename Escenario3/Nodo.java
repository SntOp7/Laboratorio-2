public class Nodo {

	private Nodo siguienteNodo;
	private Cancion valorNodo;
	
	public Nodo(Cancion valorNodo) {
		this.valorNodo = valorNodo;
	}
	
	public Nodo(Cancion cancion, Nodo siguiente) {
		super();
		this.valorNodo = cancion;
		this.siguienteNodo = siguiente;
	}
	
	public Nodo getSiguienteNodo() {
		return siguienteNodo;
	}


	public void setSiguienteNodo(Nodo siguienteNodo) {
		this.siguienteNodo = siguienteNodo;
	}


	public Cancion getValorNodo() {
		return valorNodo;
	}


	public void setValorNodo(Cancion valorNodo) {
		this.valorNodo = valorNodo;
	}
}
