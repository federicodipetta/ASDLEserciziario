package it.unicam.cs.asdl2526.tutorato.collections.sets.tree;

import java.util.*;

/**
 * Implementazione di un insieme (set) basato su un albero binario di ricerca.
 * Usa l'ordine naturale delle chiavi. Le chiavi con compareTo uguale a zero
 * sono considerate duplicate e add(null) solleva NullPointerException.
 * L'iteratore visita le chiavi in ordine crescente e supporta la rimozione.
 *
 * Prima implementare ricerca, inserimento, rimozione e visita in-order.
 * Per rimuovere un nodo con due figli, usare il suo successore in-order.
 * Le operazioni collettive di AbstractSet si appoggiano a questi metodi.
 * Come seconda parte, implementare gli estremi e le viste previste da SortedSet.
 *
 * @param <E> il tipo degli elementi contenuti nell'insieme
 */
public class BST<E extends Comparable<E>> extends AbstractSet<E> implements SortedSet<E> {
    public BST() {
        //TODO: implementare il costruttore
    }

    @Override
    public int size() {
        //TODO: implementare il metodo
        return 0;
    }

    @Override
    public boolean isEmpty() {
        //TODO: implementare il metodo
        return false;
    }

    @Override
    public boolean contains(Object o) {
        //TODO: implementare il metodo
        return false;
    }

    @Override
    public Iterator<E> iterator() {
        //TODO: implementare il metodo
        return null;
    }

    @Override
    public boolean add(E e) {
        //TODO: implementare il metodo
        return false;
    }

    @Override
    public boolean remove(Object o) {
        //TODO: implementare il metodo
        return false;
    }

    @Override
    public void clear() {
        //TODO: implementare il metodo
    }

    @Override
    public SortedSet<E> subSet(E fromElement, E toElement) {
        // Vista collegata all'albero, con estremo inferiore incluso e superiore escluso.
        //TODO: implementare il metodo
        return null;
    }

    @Override
    public SortedSet<E> headSet(E toElement) {
        // Vista collegata all'albero, con estremo superiore escluso.
        //TODO: implementare il metodo
        return null;
    }

    @Override
    public SortedSet<E> tailSet(E fromElement) {
        // Vista collegata all'albero, con estremo inferiore incluso.
        //TODO: implementare il metodo
        return null;
    }

    @Override
    public E first() {
        // Se l'albero è vuoto, sollevare NoSuchElementException.
        //TODO: implementare il metodo
        return null;
    }

    @Override
    public E last() {
        // Se l'albero è vuoto, sollevare NoSuchElementException.
        //TODO: implementare il metodo
        return null;
    }

    @Override
    public Comparator<? super E> comparator() {
        return null; // SortedSet usa null per indicare l'ordine naturale.
    }

}
