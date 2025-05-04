import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utils.MyArrayList;

import static org.junit.jupiter.api.Assertions.*;

//ZOMBIES testing
public class MyArrayListTest {

    private MyArrayList<String> list;

    @BeforeEach
    void setUp() {
        list = new MyArrayList<>();
    }

    /**
     * Z ero: Test behavior with an empty list
     */
    @Test
    void testIsEmptyInitially() {
        assertTrue(list.isEmpty(), "List should be empty initially");
    }

    /**
     * O ne: Add one element and test retrieval
     */
    @Test
    void testAddOneElement() {
        list.add("A");
        assertEquals("A", list.get(0));
        assertEquals(1, list.size());
    }

    /**
     * M any: Add multiple elements and test integrity
     */
    @Test
    void testAddMultipleElements() {
        list.add("A");
        list.add("B");
        list.add("C");
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    /**
     * B oundary: Index out of bounds when adding
     */
    @Test
    void testAddAtInvalidIndexThrowsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(1, "X"));
    }

    /**
     * I nterface: Confirm remove by index behaves correctly
     */
    @Test
    void testRemoveByIndex() {
        list.add("A");
        list.add("B");
        String removed = list.remove(0);
        assertEquals("A", removed);
        assertEquals("B", list.get(0));
        assertEquals(1, list.size());
    }

    /**
     * E rror: Test get throws correct exception on invalid index
     */
    @Test
    void testGetThrowsIllegalStateExceptionInsteadOfIndexOutOfBounds() {
        Exception exception = assertThrows(IllegalStateException.class, () -> list.get(0));
        assertTrue(exception.getMessage().contains("index"));
    }

    /**
     * S tate change: Check list changes state after adding then removing
     */
    @Test
    void testSetElement() {
        list.add("A");
        list.set(0, "B");
        assertEquals("B", list.get(0));
    }

    /**
     * Test isFull() always returns true even though capacity is expandable (potential design flaw)
     */
    @Test
    void testIsFullAlwaysReturnsTrue() {
        assertTrue(list.isFull(), "isFull should always return true per implementation");
    }

    /**
     * Test toString returns expected format
     */
    @Test
    void testToString() {
        list.add("X");
        list.add("Y");
        assertEquals("{X, Y}", list.toString());
    }

    /**
     * Test remove non-existent element throws exception
     */
    @Test
    void testRemoveNonExistentElement() {
        list.add("A");
        assertThrows(IllegalStateException.class, () -> list.remove("Z"));
    }

    /**
     * Test contains returns true for existing element
     */
    @Test
    void testContainsElement() {
        list.add("A");
        assertTrue(list.contains("A"));
    }

    /**
     * Test indexOf returns -1 for element not found
     */
    @Test
    void testIndexOfNonExistentElement() {
        list.add("A");
        assertEquals(-1, list.indexOf("Z"));
    }
}
