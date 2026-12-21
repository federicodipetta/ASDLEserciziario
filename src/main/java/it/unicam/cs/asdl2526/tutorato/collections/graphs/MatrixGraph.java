package it.unicam.cs.asdl2526.tutorato.collections.graphs;

import java.util.*;

/**
 * Classe che implementa un grafo non orientato tramite matrice di adiacenza.
 * Non sono accettate etichette dei nodi null e non sono accettate etichette
 * duplicate nei nodi (che in quel caso sono lo stesso nodo).
 *
 * I nodi sono indicizzati da 0 a nodeCount() - 1 seguendo l'ordine del loro
 * inserimento (0 è l'indice del primo nodo inserito, 1 del secondo e così via)
 * e quindi in ogni istante la matrice di adiacenza ha dimensione nodeCount() *
 * nodeCount(). La matrice, sempre quadrata, deve quindi aumentare di dimensione
 * ad ogni inserimento di un nodo. Per questo non è rappresentata tramite array
 * ma tramite ArrayList.
 *
 * La ricerca per etichetta e quella per indice devono restituire la stessa
 * istanza di GraphNode, in modo da conservare le modifiche al suo stato.
 * Si possono adattare i campi della traccia per garantire questa proprietà.
 *
 * Gli archi sono memorizzati nella matrice di adiacenza. A differenza della
 * rappresentazione standard con matrice di adiacenza, la posizione i,j della
 * matrice non contiene un flag di presenza, ma è null se i nodi i e j non sono
 * collegati da un arco e contiene un oggetto della classe GraphEdge<L> se lo
 * sono. Tale oggetto rappresenta l'arco. Un oggetto uguale (secondo equals) e
 * con lo stesso peso (se gli archi sono pesati) deve essere presente nella
 * posizione j, i della matrice.
 *
 * Sono ammessi i cappi. Inserire un arco già presente, anche con peso
 * diverso, restituisce false e lascia invariato il grafo. Sono supportate
 * le rimozioni di nodi e archi. Dopo la rimozione di un nodo gli indici
 * dei nodi rimasti devono essere consecutivi e conservarne l'ordine.
 *
 * @author Luca Tesei, Federico Di Petta(template)
 *
 *
 */
public class MatrixGraph<L> extends Graph<L> {
     /*
      * Le seguenti variabili istanza sono protected al solo scopo di agevolare
      * il JUnit testing
      */

     /*
      * Insieme dei nodi e associazione di ogni nodo con il proprio indice nella
      * matrice di adiacenza
      */
     protected List<L> nodesIndex;

     /*
      * Matrice di adiacenza, gli elementi sono null o oggetti della classe
      * GraphEdge<L>. L'uso di ArrayList permette alla matrice di aumentare di
      * dimensione gradualmente ad ogni inserimento di un nuovo nodo e di
      * ridimensionarsi se un nodo viene cancellato.
      */
     protected ArrayList<ArrayList<GraphEdge<L>>> matrix;

     /**
      * Crea un grafo vuoto.
      */
     public MatrixGraph() {
          this.matrix = new ArrayList<ArrayList<GraphEdge<L>>>();
          this.nodesIndex = new ArrayList<>();
     }

     @Override
     public int nodeCount() {
          // TODO implementare
          return -1;
     }

     @Override
     public int edgeCount() {
          // TODO implementare
          return -1;
     }

     @Override
     public void clear() {
          // TODO implementare
     }

     @Override
     public boolean isDirected() {
          return false;
     }

     /*
      * Gli indici dei nodi vanno assegnati nell'ordine di inserimento a partire
      * da zero
      */
     @Override
     public boolean addNode(L label) {
          // TODO implementare
          return false;
     }


     /*
      * Gli indici dei nodi il cui valore sia maggiore dell'indice del nodo da
      * cancellare devono essere decrementati di uno dopo la cancellazione del
      * nodo
      */
     @Override
     public void removeNode(L label) {
          // TODO implementare
     }

     @Override
     public void removeNode(int i) {
          // TODO implementare
     }

     @Override
     public GraphNode<L> getNode(L label) {
          // TODO implementare
          return null;
     }

     @Override
     public GraphNode<L> getNode(int i) {
          // TODO implementare
          return null;
     }

     @Override
     public int getNodeIndexOf(L label) {
          // TODO implementare
          return -1;
     }

     @Override
     public Set<GraphNode<L>> getNodes() {
          // TODO implementare
          return null;
     }

     @Override
     public boolean addEdge(L label1, L label2) {
          // TODO implementare
          return false;
     }

     @Override
     public boolean addWeightedEdge(L label1, L label2, double weight) {
          // TODO implementare
          return false;
     }

     @Override
     public boolean addEdge(int i, int j) {
          // TODO implementare
          return false;
     }

     @Override
     public boolean addWeightedEdge(int i, int j, double weight) {
          // TODO implementare
          return false;
     }

     @Override
     public void removeEdge(int i, int j) {
          // TODO implementare
     }

     @Override
     public GraphEdge<L> getEdge(L label1, L label2) {
          // TODO implementare
          return null;
     }

     @Override
     public GraphEdge<L> getEdge(int i, int j) {
          // TODO implementare
          return null;
     }

     @Override
     public Set<GraphNode<L>> getAdjacentNodesOf(L label) {
          // TODO implementare
          return null;
     }

     @Override
     public Set<GraphNode<L>> getAdjacentNodesOf(int i) {
          // TODO implementare
          return null;
     }


     @Override
     public Set<GraphEdge<L>> getEdgesOf(int i) {
          // TODO implementare
          return null;
     }

     @Override
     public Set<GraphEdge<L>> getIngoingEdgesOf(int i) {
          throw new UnsupportedOperationException(
                  "Operazione non supportata in un grafo non orientato");
     }

     @Override
     public Set<GraphEdge<L>> getEdges() {
          // TODO implementare
          return null;
     }
}
