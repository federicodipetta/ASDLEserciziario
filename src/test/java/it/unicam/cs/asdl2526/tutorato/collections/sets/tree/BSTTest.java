package it.unicam.cs.asdl2526.tutorato.collections.sets.tree;

import it.unicam.cs.asdl2526.tutorato.collections.sets.SetTest;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.SortedSet;

import static org.junit.jupiter.api.Assertions.*;

public class BSTTest extends SetTest {

    @Override
    public <E extends Comparable<E>> SortedSet<E> createSet() {
        return new BST<>();
    }

    @Test
    void removesRootWithTwoChildrenAndPreservesOrder() {
        SortedSet<Integer> set = createSet();
        set.addAll(Arrays.asList(8, 3, 10, 1, 6, 14, 4, 7, 13));
        assertTrue(set.remove(8));
        assertFalse(set.contains(8));
        assertEquals(Arrays.asList(1, 3, 4, 6, 7, 10, 13, 14), new ArrayList<>(set));
        assertEquals(Integer.valueOf(1), set.first());
        assertEquals(Integer.valueOf(14), set.last());
    }

    @Test
    void emptySetHasNoExtremes() {
        SortedSet<Integer> set = createSet();
        assertThrows(NoSuchElementException.class, set::first);
        assertThrows(NoSuchElementException.class, set::last);
    }

    @Test
    void retainAllRemovesThroughIterator() {
        SortedSet<Integer> set = createSet();
        set.addAll(Arrays.asList(3, 5, 1, 4));
        assertTrue(set.retainAll(Arrays.asList(1, 4)));
        assertEquals(Arrays.asList(1, 4), new ArrayList<>(set));
    }

    @Test
    void rangeViewsAreBackedByTheSet() {
        SortedSet<Integer> set = createSet();
        set.addAll(Arrays.asList(1, 2, 4, 5));
        SortedSet<Integer> view = set.subSet(2, 5);
        assertEquals(Arrays.asList(2, 4), new ArrayList<>(view));
        assertTrue(view.add(3));
        assertTrue(set.contains(3));
        assertTrue(set.remove(4));
        assertFalse(view.contains(4));
        assertThrows(IllegalArgumentException.class, () -> view.add(5));
        assertEquals(Arrays.asList(1, 2), new ArrayList<>(set.headSet(3)));
        assertEquals(Arrays.asList(3, 5), new ArrayList<>(set.tailSet(3)));
        view.clear();
        assertEquals(Arrays.asList(1, 5), new ArrayList<>(set));
    }
}
