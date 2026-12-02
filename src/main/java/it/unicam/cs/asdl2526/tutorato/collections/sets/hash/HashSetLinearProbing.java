package it.unicam.cs.asdl2526.tutorato.collections.sets.hash;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Una classe che implementa un insieme (set) utilizzando una tabella di hash con probing lineare
 * per la risoluzione delle collisioni.
 * Gli elementi null non sono ammessi. L'ordine di iterazione non è garantito.
 * I metodi addAll, containsAll, equals, hashCode e toArray sono ereditati da AbstractSet.
 * @param <E> il tipo degli elementi contenuti nell'insieme
 */
public class HashSetLinearProbing<E> extends AbstractSet<E> {

    private Node<E>[] table;
    private int size;
    private int modCount;

    private static final double LOAD_FACTOR_THRESHOLD = 0.5;
    private static final int INITIAL_CAPACITY = 16;

    public HashSetLinearProbing() {
        this(INITIAL_CAPACITY);
    }

    /**
     * Crea un insieme vuoto con la capacità indicata.
     * @throws IllegalArgumentException se la capacità non è positiva
     */
    public HashSetLinearProbing(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("La capacità deve essere positiva.");
        }
        table = newArray(capacity);
    }

    /**
     * La funzione di hash per l'elemento elem.
     * N.B. Assicurarsi che l'indice calcolato sia sempre non negativo e
     * all'interno dei limiti della tabella di hash.
     * @param elem l'elemento di cui calcolare l'hash
     * @return l'indice della tabella di hash corrispondente all'elemento
     */
    private int hash(Object elem) {
        // TODO: implementare hash
        return 0;
    }

    /**
     * Raddoppia la capacità della tabella e ricalcola la posizione degli elementi attivi.
     * Le celle DELETED vengono scartate e la dimensione logica rimane invariata.
     */
    private void resize() {
        // TODO: implementare resize
    }

    /**
     * Aggiunge un elemento all'insieme se non è già presente.
     * Durante l'aggiunta si utilizza il metodo di risoluzione delle collisioni.
     * Con hash ben distribuiti e fattore di carico limitato, il costo atteso ammortizzato è O(1).
     * @param e un elemento diverso da null
     * @return {@code true} se l'elemento è stato aggiunto, {@code false} se era già presente.
     */
    @Override
    public boolean add(E e) {
        // TODO: cerca eventuali duplicati prima di riutilizzare una cella DELETED; ridimensiona se necessario
        return false;
    }

    @Override
    public boolean contains(Object o) {
        // TODO: cerca l'elemento usando probe
        return false;
    }

    @Override
    public boolean remove(Object o) {
        // TODO: usa probe e, se trovi l'elemento, marca la cella DELETED
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        // TODO: ripristina capacità iniziale e size, aggiornando modCount
    }

    @Override
    public Iterator<E> iterator() {
        return new HashSetIterator();
    }

    /**
     * Crea un nuovo array di elementi di tipo E, siccome java non permette di creare array generici
     * metto questa Utility method che usa un cast.
     * @param capacity la capacità del nuovo array
     * @return nuovo array di elementi di tipo E
     */
    @SuppressWarnings("unchecked")
    private Node<E>[] newArray(int capacity) {
        return (Node<E>[]) new Node[capacity];
    }
    /**
     * Restituisce l'indice dell'elemento attivo, oppure -1 se è assente.
     * Prosegue attraverso DELETED e si ferma su una cella mai occupata o dopo un giro completo.
     */
    private int probe(Object element) {
        // TODO: implementare la ricerca con probing lineare
        return -1;
    }

    @Override
    public boolean removeAll(Collection<?> elements) {
        if (elements == this) {
            if (isEmpty()) {
                return false;
            }
            clear();
            return true;
        }

        boolean changed = false;
        for (Object element : elements) {
            changed |= remove(element);
        }
        return changed;
    }

    // Operazione facoltativa, fuori dall'esercizio.
    @Override
    public boolean retainAll(Collection<?> elements) {
        throw new UnsupportedOperationException();
    }

    /**
     * Iteratore per l'insieme basato su tabella di hash con probing lineare.
     * Conserva la versione della tabella alla creazione e visita solo gli elementi attivi.
     */
    protected class HashSetIterator implements Iterator<E> {
        /**
         * Controlla se ci sono altri elementi nell'iteratore.
         * @return {@code true} se ci sono altri elementi, {@code false} altrimenti oppure se sono state fatte modifiche
         */
        @Override
        public boolean hasNext() {
            // TODO: verifica modCount e avanza fino alla prossima cella attiva
            return false;
        }

        /**
         * Restituisce il prossimo elemento dell'iteratore.
         * @return il prossimo elemento dell'iteratore
         * @throws NoSuchElementException se non ci sono più elementi da iterare.
         * @throws IllegalStateException se sono avvenute modifiche alla collezione dopo la creazione dell'iteratore.
         */
        @Override
        public E next() {
            // TODO: controlla le eccezioni, poi restituisci l'elemento e avanza
            return null;
        }
    }

    /**
     * Nodo della tabella di hash con linear probing. Il nodo consente di marcare un elemento come
     * DELETED senza rimuoverlo fisicamente dalla tabella.
     * @param <E> il tipo dell'elemento memorizzato nel nodo
     */
    private static class Node<E> {
        E value;
        boolean isDeleted;

        Node(E value) {
            this.value = value;
            this.isDeleted = false;
        }

        public E getValue() {
            return value;
        }

        public void markDeleted() {
            this.isDeleted = true;
        }
    }
}
