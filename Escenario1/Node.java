public class Node<Turno> {

	private Node<Turno> siguienteNode;
	private Turno valorNode;
	
	public Node(Turno valorNode) {
		this.valorNode = valorNode;
	}
	
	public Node(Turno dato, Node<Turno> siguiente) {
		super();
		this.valorNode = dato;
		this.siguienteNode = siguiente;
	}
	
	public Node<Turno> getSiguienteNode() {
		return siguienteNode;
	}


	public void setSiguienteNode(Node<Turno> siguienteNode) {
		this.siguienteNode = siguienteNode;
	}


	public Turno getValorNode() {
		return valorNode;
	}


	public void setValorNode(Turno valorNode) {
		this.valorNode = valorNode;
	}
}
