package it.unicam.cs.asdl2526.tutorato.collections.graphs;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Grafo non orientato con cappi, senza archi paralleli. La posizione di
 * ciascun nodo nella lista identifica la sua riga e la sua colonna.
 * La ricerca per etichetta è lineare, l'accesso per indice è costante.
 *
 * <p>La matrice è quadrata e simmetrica. Una cella nulla indica l'assenza
 * dell'arco, le celle (i, j) e (j, i) condividono la stessa istanza.
 * Un nuovo inserimento a estremi già collegati lascia invariato il peso.
 *
 * <p>I metodi che restituiscono insiemi ne creano di nuovi. I nodi e gli
 * archi restituiti sono quelli interni, quindi le modifiche ai metadati
 * dei nodi e ai pesi degli archi si riflettono nel grafo.
 *
 * @author Luca Tesei, Federico Di Petta (template)
 */
public class MatrixGraph<L> extends Graph<L> {

    protected final List<GraphNode<L>> nodesIndex = new ArrayList<>();
    protected final ArrayList<ArrayList<GraphEdge<L>>> matrix = new ArrayList<>();
    private int edgeCount;

    @Override
    public int nodeCount() {
        return nodesIndex.size();
    }

    @Override
    public int edgeCount() {
        return edgeCount;
    }

    @Override
    public void clear() {
        nodesIndex.clear();
        matrix.clear();
        edgeCount = 0;
    }

    @Override
    public boolean isDirected() {
        return false;
    }

    private int findIndex(L label) {
        Objects.requireNonNull(label, "Etichetta nulla");
        for (int i = 0; i < nodeCount(); i++)
            if (nodesIndex.get(i).getLabel().equals(label))
                return i;
        return -1;
    }

    @Override
    public boolean addNode(L label) {
        if (findIndex(label) >= 0)
            return false;

        nodesIndex.add(new GraphNode<>(label));
        for (List<GraphEdge<L>> row : matrix)
            row.add(null);

        ArrayList<GraphEdge<L>> newRow = new ArrayList<>(nodeCount());
        for (int j = 0; j < nodeCount(); j++)
            newRow.add(null);
        matrix.add(newRow);
        return true;
    }

    @Override
    public void removeNode(L label) {
        removeNode(getNodeIndexOf(label));
    }

    @Override
    public void removeNode(int i) {
        // La riga rimossa contiene ogni arco incidente una volta, anche il cappio.
        for (GraphEdge<L> edge : matrix.remove(i))
            if (edge != null)
                edgeCount--;
        for (List<GraphEdge<L>> row : matrix)
            row.remove(i);
        nodesIndex.remove(i);
    }

    @Override
    public GraphNode<L> getNode(L label) {
        int i = findIndex(label);
        return i < 0 ? null : getNode(i);
    }

    @Override
    public GraphNode<L> getNode(int i) {
        return nodesIndex.get(i);
    }

    @Override
    public int getNodeIndexOf(L label) {
        int i = findIndex(label);
        if (i < 0)
            throw new IllegalArgumentException("Nodo assente: " + label);
        return i;
    }

    @Override
    public Set<GraphNode<L>> getNodes() {
        return new HashSet<>(nodesIndex);
    }

    @Override
    public boolean addEdge(L label1, L label2) {
        return addWeightedEdge(label1, label2, Double.NaN);
    }

    @Override
    public boolean addWeightedEdge(L label1, L label2, double weight) {
        Objects.requireNonNull(label2, "Etichetta nulla");
        return addWeightedEdge(getNodeIndexOf(label1), getNodeIndexOf(label2), weight);
    }

    @Override
    public boolean addEdge(int i, int j) {
        return addWeightedEdge(i, j, Double.NaN);
    }

    @Override
    public boolean addWeightedEdge(int i, int j, double weight) {
        if (getEdge(i, j) != null)
            return false;
        GraphEdge<L> edge = new GraphEdge<>(getNode(i), getNode(j), false, weight);
        matrix.get(i).set(j, edge);
        matrix.get(j).set(i, edge);
        edgeCount++;
        return true;
    }

    @Override
    public void removeEdge(int i, int j) {
        if (getEdge(i, j) == null)
            throw new IllegalArgumentException("Arco assente");
        matrix.get(i).set(j, null);
        matrix.get(j).set(i, null);
        edgeCount--;
    }

    @Override
    public GraphEdge<L> getEdge(L label1, L label2) {
        Objects.requireNonNull(label2, "Etichetta nulla");
        return getEdge(getNodeIndexOf(label1), getNodeIndexOf(label2));
    }

    @Override
    public GraphEdge<L> getEdge(int i, int j) {
        return matrix.get(i).get(j);
    }

    @Override
    public Set<GraphNode<L>> getAdjacentNodesOf(L label) {
        return getAdjacentNodesOf(getNodeIndexOf(label));
    }

    @Override
    public Set<GraphNode<L>> getAdjacentNodesOf(int i) {
        List<GraphEdge<L>> row = matrix.get(i);
        Set<GraphNode<L>> adjacent = new HashSet<>();
        for (int j = 0; j < row.size(); j++)
            if (row.get(j) != null)
                adjacent.add(getNode(j));
        return adjacent;
    }

    @Override
    public Set<GraphEdge<L>> getEdgesOf(int i) {
        Set<GraphEdge<L>> edges = new HashSet<>();
        for (GraphEdge<L> edge : matrix.get(i))
            if (edge != null)
                edges.add(edge);
        return edges;
    }

    @Override
    public Set<GraphEdge<L>> getEdges() {
        Set<GraphEdge<L>> edges = new HashSet<>();
        // Basta il triangolo superiore, diagonale compresa.
        for (int i = 0; i < nodeCount(); i++) {
            for (int j = i; j < nodeCount(); j++) {
                GraphEdge<L> edge = getEdge(i, j);
                if (edge != null)
                    edges.add(edge);
            }
        }
        return edges;
    }

    @Override
    public Set<GraphEdge<L>> getIngoingEdgesOf(int i) {
        throw new UnsupportedOperationException(
                "Operazione non supportata in un grafo non orientato");
    }
}
