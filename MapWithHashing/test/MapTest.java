import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.map.Map;

/**
 * JUnit test fixture for {@code Map<String, String>}'s constructor and kernel
 * methods.
 *
 * @author Haresh Murugesan and Xiansheng Dou
 *
 */
public abstract class MapTest {

    /**
     * Invokes the appropriate {@code Map} constructor for the implementation
     * under test and returns the result.
     *
     * @return the new map
     * @ensures constructorTest = {}
     */
    protected abstract Map<String, String> constructorTest();

    /**
     * Invokes the appropriate {@code Map} constructor for the reference
     * implementation and returns the result.
     *
     * @return the new map
     * @ensures constructorRef = {}
     */
    protected abstract Map<String, String> constructorRef();

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the implementation
     * under test type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsTest = [pairs in args]
     */
    private Map<String, String> createFromArgsTest(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorTest();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i])
                    : "" + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the reference
     * implementation type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsRef = [pairs in args]
     */
    private Map<String, String> createFromArgsRef(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorRef();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i])
                    : "" + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    /** tests the constructor for the hash map **/
    @Test
    public void testConstructorMap() {
        Map<String, String> test = this.constructorTest();
        Map<String, String> ref = this.constructorRef();
        assertEquals(ref, test);
    }

    /** tests the add method for the hash map **/
    @Test
    public void testAddMethod() {
        Map<String, String> test = this.createFromArgsTest();
        Map<String, String> ref = this.createFromArgsRef();

        test.add("key1", "1");
        ref.add("key1", "1");

        assertEquals(ref.size(), test.size());
        assertTrue(test.hasKey("key1"));
        assertEquals(ref.value("key1"), test.value("key1"));
    }

    /** tests the remove method **/
    @Test
    public void testRemoveMap() {
        Map<String, String> test = this.createFromArgsTest("key1", "1", "key2", "2");
        Map<String, String> ref = this.createFromArgsRef("key1", "1", "key2", "2");

        String removedTest = test.remove("key1").key();
        String removedRef = ref.remove("key1").key();

        assertEquals(removedRef, removedTest);
        assertEquals(ref.size(), test.size());
        assertFalse(test.hasKey("key1"));
    }

    /** tests the removeAny method **/
    @Test
    public void testRemoveAnyMap() {
        Map<String, String> test = this.createFromArgsTest("key1", "1", "key2", "2");
        Map<String, String> ref = this.createFromArgsRef("key1", "1", "key2", "2");

        Map.Pair<String, String> removedTest = test.removeAny();
        Map.Pair<String, String> removedRef = ref.removeAny();

        assertEquals(removedRef, removedTest);
        assertEquals(ref.size(), test.size());
        assertFalse(test.hasKey("key1"));
    }

    /** tests the value method **/
    @Test
    public void testValueMap() {
        Map<String, String> test = this.createFromArgsTest("key1", "1", "key2", "2");
        Map<String, String> ref = this.createFromArgsRef("key1", "1", "key2", "2");

        String testValue = test.value("key1");
        String refValue = ref.value("key1");

        assertEquals(testValue, refValue);
        assertEquals(test, ref);
    }

    /** tests the has key method **/
    @Test
    public void testHasKeyMap() {
        Map<String, String> test = this.createFromArgsTest("key1", "1", "key2", "2");
        Map<String, String> ref = this.createFromArgsRef("key1", "1", "key2", "2");
        String keyChecker = "key1";

        boolean testBool = test.hasKey(keyChecker);
        boolean refBool = ref.hasKey(keyChecker);

        assertEquals(testBool, refBool);
        assertEquals(test, ref);
    }

    /** tests the size method **/
    @Test
    public void testSizeMap() {
        Map<String, String> test = this.createFromArgsTest("key1", "1", "key2", "2");
        Map<String, String> ref = this.createFromArgsRef("key1", "1", "key2", "2");

        int testSize = test.size();
        int refSize = ref.size();

        assertEquals(testSize, refSize);
        assertEquals(test, ref);
    }
}
