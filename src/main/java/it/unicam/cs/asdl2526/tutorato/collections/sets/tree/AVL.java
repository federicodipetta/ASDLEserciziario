package it.unicam.cs.asdl2526.tutorato.collections.sets.tree;

import java.util.ArrayList;
import java.util.List;

/** Albero AVL di interi senza duplicati. */
public class AVL {
    protected class AVLNode {
        public AVLNode left, right;
        public int value;
        public int height;

        AVLNode(int value) {
            this.value = value;
            this.height = 1;
        }
    }

    protected AVLNode root;

    protected static int getHeight(AVLNode node) {
        return node == null ? 0 : node.height;
    }

    protected static int getBalance(AVLNode node) {
        return node == null ? 0 : getHeight(node.left) - getHeight(node.right);
    }

    private static void updateHeight(AVLNode node) {
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }

    /** Aggiunge un valore in O(log n), restituendo false se ? gi? presente. */
    public boolean add(int value) {
        if (contains(value)) {
            return false;
        }
        root = insert(root, value);
        return true;
    }

    private AVLNode insert(AVLNode node, int value) {
        if (node == null) {
            return new AVLNode(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }
        updateHeight(node);
        return rebalance(node);
    }

    private AVLNode rebalance(AVLNode node) {
        int balance = getBalance(node);
        if (balance > 1) {
            if (getBalance(node.left) < 0) {
                node.left = rotateLeft(node.left);
            }
            return rotateRight(node);
        }
        if (balance < -1) {
            if (getBalance(node.right) > 0) {
                node.right = rotateRight(node.right);
            }
            return rotateLeft(node);
        }
        return node;
    }

    private AVLNode rotateLeft(AVLNode node) {
        AVLNode newRoot = node.right;
        node.right = newRoot.left;
        newRoot.left = node;
        // Aggiorna prima il nodo che ? sceso: ora ? un figlio della nuova radice.
        updateHeight(node);
        updateHeight(newRoot);
        return newRoot;
    }

    private AVLNode rotateRight(AVLNode node) {
        AVLNode newRoot = node.left;
        node.left = newRoot.right;
        newRoot.right = node;
        updateHeight(node);
        updateHeight(newRoot);
        return newRoot;
    }

    public boolean contains(int value) {
        AVLNode node = root;
        while (node != null) {
            if (value == node.value) {
                return true;
            }
            node = value < node.value ? node.left : node.right;
        }
        return false;
    }

    /** Visita sinistra, nodo, destra e restituisce i valori in ordine crescente. */
    public List<Integer> InOrderVisit() {
        List<Integer> values = new ArrayList<>();
        visitInOrder(root, values);
        return values;
    }

    private void visitInOrder(AVLNode node, List<Integer> values) {
        if (node == null) {
            return;
        }
        visitInOrder(node.left, values);
        values.add(node.value);
        visitInOrder(node.right, values);
    }

    /** Visita sinistra, destra, nodo. */
    public List<Integer> postOrder() {
        List<Integer> values = new ArrayList<>();
        visitPostOrder(root, values);
        return values;
    }

    private void visitPostOrder(AVLNode node, List<Integer> values) {
        if (node == null) {
            return;
        }
        visitPostOrder(node.left, values);
        visitPostOrder(node.right, values);
        values.add(node.value);
    }
}
