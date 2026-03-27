
import java.util.Iterator;

public class ListaSimple<Turno extends Comparable<Turno>> implements Iterable<Turno> {
	
	private Node<Turno> NodePrimero;
	private Node<Turno> NodeUltimo;
	private int tamanio;
	

	public ListaSimple() {
		NodePrimero = null;
		NodePrimero = null;
		tamanio = 0;
	}
	
	public void agregar(Turno valorNode) {
		
		Node<Turno> Node = new Node<>(valorNode);
		
		if( estaVacia() ) {
			NodePrimero = NodeUltimo = Node;
		}else {
			NodeUltimo.setSiguienteNode(Node);
			NodeUltimo = Node;
		}
		
		tamanio++;
	}

	public void atenderSiguiente(){
		System.out.println("Pase el turno: "+NodePrimero.getValorNode());
		System.out.println("Turno atendido");
		NodePrimero = NodePrimero.getSiguienteNode();
		System.out.println("El siguiente turno es: "+consultarSiguienteTurno());
		tamanio--;
	}
	
	public Turno consultarSiguienteTurno() {
		if(estaVacia()){
			throw new RuntimeException("La lista esta vacia");
		}
		return NodePrimero.getValorNode();
	}
		
	public boolean estaVacia() {
		return(NodePrimero == null)?true:false;
	}

	public void imprimirLista() {
		
		Node<Turno> aux = NodePrimero;
		
		while(aux!=null) {
			System.out.print( aux.getValorNode()+"\t" );
			aux = aux.getSiguienteNode();			
		}
		
		System.out.println();
	}
	
	
	@Override
	public Iterator<Turno> iterator() {
		return new IteradorListaSimple(NodePrimero);
	}
	
	protected class IteradorListaSimple implements Iterator<Turno>{

		private Node<Turno> Node;
		private int posicion;
		public IteradorListaSimple(Node<Turno> Node) {
			this.Node = Node;
			this.posicion = 0;
		}
		
		@Override
		public boolean hasNext() {
			return Node!=null;
		}

		@Override
		public Turno next() {
			Turno valor = Node.getValorNode();
			Node = Node.getSiguienteNode();
			posicion++;
			return valor;
		}
		
		public int getPosicion() {
			return posicion;
		}
		
	}
	
	public Node<Turno> getNodePrimero() {
		return NodePrimero;
	}

	public void setNodePrimero(Node<Turno> NodePrimero) {
		this.NodePrimero = NodePrimero;
	}

	public int getTamanio() {
		return tamanio;
	}

	public void setTamanio(int tamanio) {
		this.tamanio = tamanio;
	}

}
