package it.unicam.cs.asdl2526.tutorato.collections.sets.tree;

import java.util.AbstractSet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedSet;

/**
 * Insieme ordinato basato su un albero binario di ricerca non bilanciato.
 * Ricerca, inserimento e rimozione richiedono tempo O(h), con h altezza dell'albero.
 *
 * @param <E> il tipo delle chiavi, ordinate secondo il loro ordine naturale
 */
public class BST<E extends Comparable<E>> extends AbstractSet<E> implements SortedSet<E> {
    private static class Node<E> {
        private E value;
        private Node<E> left;
        private Node<E> right;

        private Node(E value) {
            this.value = value;
        }
    }

    private Node<E> root;
    private int size;

    @Override
    public int size() {
        return size;
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean contains(Object o) {
        E value = (E) Objects.requireNonNull(o);
        Node<E> node = root;
        while (node != null) {
            int comparison = value.compareTo(node.value);
            if (comparison == 0) {
                return true;
            }
            node = comparison < 0 ? node.left : node.right;
        }
        return false;
    }

    @Override
    public boolean add(E value) {
        Objects.requireNonNull(value);
        Node<E> parent = null;
        Node<E> node = root;
        int comparison = 0;
        while (node != null) {
            comparison = value.compareTo(node.value);
            if (comparison == 0) {
                return false;
            }
            parent = node;
            node = comparison < 0 ? node.left : node.right;
        }

        replaceChild(parent, new Node<>(value), comparison < 0);
        size++;
        return true;
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean remove(Object o) {
        E value = (E) Objects.requireNonNull(o);
        Node<E> parent = null;
        Node<E> node = root;
        while (node != null) {
            int comparison = value.compareTo(node.value);
            if (comparison == 0) {
                break;
            }
            parent = node;
            node = comparison < 0 ? node.left : node.right;
        }
        if (node == null) {
            return false;
        }

        if (node.left != null && node.right != null) {
            // Copia il successore in-order e scollegalo dalla sua posizione originale.
            parent = node;
            Node<E> successor = node.right;
            while (successor.left != null) {
                parent = successor;
                successor = successor.left;
            }
            node.value = successor.value;
            node = successor;
        }
        Node<E> replacement = node.left != null ? node.left : node.right;
        replaceChild(parent, replacement, parent != null && parent.left == node);
        size--;
        return true;
    }

    private void replaceChild(Node<E> parent, Node<E> replacement, boolean onLeft) {
        if (parent == null) {
            root = replacement;
        } else if (onLeft) {
            parent.left = replacement;
        } else {
            parent.right = replacement;
        }
    }

    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public Iterator<E> iterator() {
        return iterator(null, null);
    }

    private Iterator<E> iterator(E lower, E upper) {
        // La visita salva le chiavi: iterator.remove() puo' cosi' modificare i nodi
        // dell'albero senza invalidare la visita, anche nel caso con due figli.
        List<E> values = new ArrayList<>();
        Deque<Node<E>> stack = new ArrayDeque<>();
        Node<E> node = root;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                if (lower != null && node.value.compareTo(lower) < 0) {
                    node = node.right;
                } else {
                    stack.push(node);
                    node = node.left;
                }
            }
            if (stack.isEmpty()) {
                break;
            }
            node = stack.pop();
            if (upper != null && node.value.compareTo(upper) >= 0) {
                break;
            }
            values.add(node.value);
            node = node.right;
        }

        Iterator<E> ordered = values.iterator();
        return new Iterator<E>() {
            private E current;

            @Override
            public boolean hasNext() {
                return ordered.hasNext();
            }

            @Override
            public E next() {
                current = ordered.next();
                return current;
            }

            @Override
            public void remove() {
                if (current == null) {
                    throw new IllegalStateException();
                }
                BST.this.remove(current);
                current = null;
            }
        };
    }

    @Override
    public E first() {
        if (root == null) {
            throw new NoSuchElementException();
        }
        Node<E> node = root;
        while (node.left != null) {
            node = node.left;
        }
        return node.value;
    }

    @Override
    public E last() {
        if (root == null) {
            throw new NoSuchElementException();
        }
        Node<E> node = root;
        while (node.right != null) {
            node = node.right;
        }
        return node.value;
    }

    @Override
    public Comparator<? super E> comparator() {
        return null;
    }

    @Override
    public SortedSet<E> subSet(E fromElement, E toElement) {
        return new RangeView(Objects.requireNonNull(fromElement), Objects.requireNonNull(toElement));
    }

    @Override
    public SortedSet<E> headSet(E toElement) {
        return new RangeView(null, Objects.requireNonNull(toElement));
    }

    @Override
    public SortedSet<E> tailSet(E fromElement) {
        return new RangeView(Objects.requireNonNull(fromElement), null);
    }

    /** Vista sullo stesso albero, con limite inferiore incluso e superiore escluso. */
    private class RangeView extends AbstractSet<E> implements SortedSet<E> {
        private final E lower;
        private final E upper;

        private RangeView(E lower, E upper) {
            if (lower != null && upper != null && lower.compareTo(upper) > 0) {
                throw new IllegalArgumentException("Estremi invertiti");
            }
            this.lower = lower;
            this.upper = upper;
        }

        private boolean inRange(E value, boolean allowUpper) {
            Objects.requireNonNull(value);
            if (lower != null && value.compareTo(lower) < 0) {
                return false;
            }
            if (upper == null) {
                return true;
            }
            int comparison = value.compareTo(upper);
            return comparison < 0 || (allowUpper && comparison == 0);
        }

        private E checkEndpoint(E value, boolean exclusive) {
            if (!inRange(value, exclusive)) {
                throw new IllegalArgumentException("Estremo fuori dalla vista");
            }
            return value;
        }

        @Override
        public boolean add(E value) {
            return BST.this.add(checkEndpoint(value, false));
        }

        @SuppressWarnings("unchecked")
        @Override
        public boolean contains(Object o) {
            return inRange((E) o, false) && BST.this.contains(o);
        }

        @SuppressWarnings("unchecked")
        @Override
        public boolean remove(Object o) {
            return inRange((E) o, false) && BST.this.remove(o);
        }

        @Override
        public int size() {
            int count = 0;
            for (E value : this) {
                count++;
            }
            return count;
        }

        @Override
        public Iterator<E> iterator() {
            return BST.this.iterator(lower, upper);
        }

        @Override
        public E first() {
            return iterator().next();
        }

        @Override
        public E last() {
            Iterator<E> ordered = iterator();
            E last = ordered.next();
            while (ordered.hasNext()) {
                last = ordered.next();
            }
            return last;
        }

        @Override
        public Comparator<? super E> comparator() {
            return BST.this.comparator();
        }

        @Override
        public SortedSet<E> subSet(E fromElement, E toElement) {
            return new RangeView(checkEndpoint(fromElement, false), checkEndpoint(toElement, true));
        }

        @Override
        public SortedSet<E> headSet(E toElement) {
            return new RangeView(lower, checkEndpoint(toElement, true));
        }

        @Override
        public SortedSet<E> tailSet(E fromElement) {
            return new RangeView(checkEndpoint(fromElement, false), upper);
        }
    }
}
