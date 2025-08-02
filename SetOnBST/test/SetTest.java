import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.set.Set;

/**
 * JUnit test fixture for {@code Set<String>}'s constructor and kernel methods.
 *
 * @author Haresh Murugesan and Xiansheng Dou
 *
 */
public abstract class SetTest {

    /**
     * Invokes the appropriate {@code Set} constructor for the implementation
     * under test and returns the result.
     *
     * @return the new set
     * @ensures constructorTest = {}
     */
    protected abstract Set<String> constructorTest();

    /**
     * Invokes the appropriate {@code Set} constructor for the reference
     * implementation and returns the result.
     *
     * @return the new set
     * @ensures constructorRef = {}
     */
    protected abstract Set<String> constructorRef();

    /**
     * Creates and returns a {@code Set<String>} of the implementation under
     * test type with the given entries.
     *
     * @param args
     *            the entries for the set
     * @return the constructed set
     * @requires [every entry in args is unique]
     * @ensures createFromArgsTest = [entries in args]
     */
    private Set<String> createFromArgsTest(String... args) {
        Set<String> set = this.constructorTest();
        for (String s : args) {
            assert !set.contains(s) : "Violation of: every entry in args is unique";
            set.add(s);
        }
        return set;
    }

    /**
     * Creates and returns a {@code Set<String>} of the reference implementation
     * type with the given entries.
     *
     * @param args
     *            the entries for the set
     * @return the constructed set
     * @requires [every entry in args is unique]
     * @ensures createFromArgsRef = [entries in args]
     */
    private Set<String> createFromArgsRef(String... args) {
        Set<String> set = this.constructorRef();
        for (String s : args) {
            assert !set.contains(s) : "Violation of: every entry in args is unique";
            set.add(s);
        }
        return set;
    }

    /**
     * Tests adding an element to an empty set.
     */
    @Test
    public void testAddToEmptySet() {
        Set<String> n = this.createFromArgsTest();
        Set<String> nExpected = this.createFromArgsRef("1");

        n.add("1");

        assertEquals(n, nExpected);
    }

    /**
     * Tests adding an element to the right subtree.
     */
    @Test
    public void testAddToRightSubtree() {
        Set<String> n = this.createFromArgsTest("2", "1", "3");
        Set<String> nExpected = this.createFromArgsRef("2", "1", "3", "4");

        n.add("4");

        assertEquals(n, nExpected);
    }

    /**
     * Tests adding an element to the middle of the right subtree.
     */
    @Test
    public void testAddToMiddleOfRightSubtree() {
        Set<String> n = this.createFromArgsTest("2", "1", "4");
        Set<String> nExpected = this.createFromArgsRef("2", "1", "3", "4");

        n.add("3");

        assertEquals(n, nExpected);
    }

    /**
     * Tests adding an element to the left subtree.
     */
    @Test
    public void testAddToLeftSubtree() {
        Set<String> n = this.createFromArgsTest("2");
        Set<String> nExpected = this.createFromArgsRef("2", "1");

        n.add("1");

        assertEquals(n, nExpected);
    }

    /**
     * Tests adding an element to the middle of the left subtree.
     */
    @Test
    public void testAddToMiddleOflefttSubtree() {
        Set<String> n = this.createFromArgsTest("3", "1", "4");
        Set<String> nExpected = this.createFromArgsRef("3", "1", "2", "4");

        n.add("2");

        assertEquals(n, nExpected);
    }

    /**
     * Tests removing the only element in a set, resulting in an empty set.
     */
    @Test
    public void testRemoveOnlyElement() {
        Set<String> n = this.createFromArgsTest("1");
        Set<String> nExpected = this.createFromArgsRef();

        String removed = n.remove("1");

        assertEquals(n, nExpected);
        assertEquals(removed, "1");
    }

    /**
     * Tests removing an element from the right subtree.
     */
    @Test
    public void testRemoveFromRightSubtree() {
        Set<String> n = this.createFromArgsTest("1", "2", "3");
        Set<String> nExpected = this.createFromArgsRef("1", "3");

        String removed = n.remove("2");

        assertEquals(n, nExpected);
        assertEquals(removed, "2");
    }

    /**
     * Tests removing an element from the left subtree.
     */
    @Test
    public void testRemoveFromleftSubtree() {
        Set<String> n = this.createFromArgsTest("2", "1", "3");
        Set<String> nExpected = this.createFromArgsRef("2", "3");

        String removed = n.remove("1");

        assertEquals(n, nExpected);
        assertEquals(removed, "1");
    }

    /**
     * Tests removing the rightmost element.
     */
    @Test
    public void testRemoveRightmostElement() {
        Set<String> n = this.createFromArgsTest("1", "2", "3");
        Set<String> nExpected = this.createFromArgsRef("1", "2");

        String removed = n.remove("3");

        assertEquals(n, nExpected);
        assertEquals(removed, "3");
    }

    /**
     * Tests removing the root when the left subtree is empty.
     */
    @Test
    public void testRemoveRootWithEmptyLeft() {
        Set<String> n = this.createFromArgsTest("1", "2", "3");
        Set<String> nExpected = this.createFromArgsRef("2", "3");

        String removed = n.remove("1");

        assertEquals(n, nExpected);
        assertEquals(removed, "1");
    }

    /**
     * Tests removing the root when the right subtree is empty.
     */
    @Test
    public void testRemoveRootWithEmptyRight() {
        Set<String> n = this.createFromArgsTest("2", "1");
        Set<String> nExpected = this.createFromArgsRef("1");

        String removed = n.remove("2");

        assertEquals(n, nExpected);
        assertEquals(removed, "2");
    }

    /**
     * Tests removing the root when the left subtree is empty.
     */
    @Test
    public void testRemoveRootWithnonEmptySubtree() {
        Set<String> n = this.createFromArgsTest("2", "1", "3");
        Set<String> nExpected = this.createFromArgsRef("1", "3");

        String removed = n.remove("2");

        assertEquals(n, nExpected);
        assertEquals(removed, "2");
    }

    /**
     * Tests removeAny on a non-empty set.
     */
    @Test
    public void testRemoveAnyFromNonEmptySet() {

        Set<String> n = this.createFromArgsTest("2", "1", "3", "4");
        Set<String> nExpected = this.createFromArgsRef("2", "3", "4");

        String removed = n.removeAny();
        String value = "1";
        assertEquals(removed, value);
        assertEquals(n, nExpected);
    }

    /**
     * Tests removeAny to clear the set.
     */
    @Test
    public void testRemoveAnyUntilEmpty() {
        Set<String> n = this.createFromArgsTest("1", "2", "3");

        while (n.size() > 0) {
            n.removeAny();
        }
        assertEquals(0, n.size());
    }

    /**
     * Tests removeAny removed valid value.
     */
    @Test
    public void testRemoveAnyValidElement() {
        Set<String> n = this.createFromArgsTest("5", "6", "7", "8");
        Set<String> nExpected = this.createFromArgsRef("5", "6", "7", "8");

        String removed = n.removeAny();
        assertEquals(true, nExpected.contains(removed));
    }

    /**
     * Tests contains on the root when both children are non-empty, when true.
     */
    @Test
    public void testContainsElementAtRoot() {
        Set<String> n = this.createFromArgsTest("2", "1", "3");
        boolean contain = n.contains("2");
        assertEquals(true, contain);
    }

    /**
     * Tests contains on the left subtree when true.
     */
    @Test
    public void testContainsElementAtLeftTree() {

        Set<String> n = this.createFromArgsTest("1", "2", "3");

        boolean contain = n.contains("2");

        assertEquals(true, contain);
    }

    /**
     * Tests checking if a set contains an element.
     */
    @Test
    public void testContainsExistingElement() {
        Set<String> n = this.createFromArgsTest("2", "1", "3");

        assertEquals(true, n.contains("3"));
    }

    /**
     * Tests checking if a set does not contain an element.
     */
    @Test
    public void testDoesNotContainElement() {
        Set<String> n = this.createFromArgsTest("2", "1", "3");

        assertEquals(false, n.contains("9"));
    }

    /**
     * Tests getting the size of an empty set.
     */
    @Test
    public void testSizeOfEmptySet() {
        Set<String> n = this.createFromArgsTest();

        assertEquals(n.size(), 0);
    }

    /**
     * Tests getting the size of a set with one element.
     */
    @Test
    public void testSizeOfSingleElementSet() {
        Set<String> n = this.createFromArgsTest("1");

        assertEquals(n.size(), 1);
    }

    /**
     * Tests getting the size of a set with multiple elements.
     */
    @Test
    public void testSizeOfMultipleElementSet() {
        Set<String> n = this.createFromArgsTest("1", "2", "3");

        assertEquals(n.size(), 3);
    }

    /**
     * Tests getting the size of a set with multiple elements.
     */
    @Test
    public void testSizeOfMoreElementSet() {
        Set<String> n = this.createFromArgsTest("a", "b", "c", "d", "e", "f", "g", "h",
                "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w",
                "x", "y", "z");

        assertEquals(n.size(), 26);
    }

}
