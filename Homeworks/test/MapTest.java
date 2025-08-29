import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.map.Map;
import components.map.Map.Pair;

/**
 * JUnit test fixture for {@code Map<String, String>}'s constructor and kernel
 * methods.
 *
 * @author Put your name here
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

    // TODO - add test cases for constructor, add, remove, removeAny, value,
    // hasKey, and size

    /**
     * Test for Constructor.
     */
    @Test
    public final void constructorTest1() {
        Map<String, String> result = this.constructorTest();
        Map<String, String> expected = this.constructorRef();
        assertEquals(expected, result);

    }

    /**
     * Test for Add.
     */
    @Test
    public final void addTest1() {
        Map<String, String> result = this.createFromArgsTest("red", "blue", "white",
                "black");
        Map<String, String> expected = this.createFromArgsRef("red", "blue", "white",
                "black", "good", "bad");

        result.add("good", "bad");

        boolean check = false;
        for (Pair<String, String> p : expected) {
            if (result.hasKey(p.key()) && result.hasValue(p.value())
                    && result.key(p.value()).equals(p.key())) {
                check = true;
            }
        }
        assertTrue(check);
    }

    /**
     * Test for Remove.
     */
    @Test
    public final void removeTest1() {
        Map<String, String> result = this.createFromArgsTest("red", "blue", "white",
                "black");
        Map<String, String> expected = this.createFromArgsRef("white", "black");

        result.remove("red");
        assertTrue(!result.hasKey("red") && result.equals(expected));

    }

    /**
     * Test for RemoveAny.
     */
    @Test
    public final void removeAnyTest1() {
        Map<String, String> result = this.createFromArgsTest("red", "blue", "white",
                "black");

        int s1 = result.size();
        result.removeAny();
        int s2 = result.size();

        assertTrue(s2 == s1 - 1);
    }

    /**
     * Test for Value.
     */
    @Test
    public final void valueTest1() {
        Map<String, String> result = this.createFromArgsTest("red", "blue", "white",
                "black");
        String test1 = result.value("red");
        String test2 = result.value("white");

        assertTrue(test1.equals("blue") && test2.equals("black"));
    }

    /**
     *
     * Test for HasKey.
     */
    @Test
    public final void hasKeyTest1() {
        Map<String, String> result = this.createFromArgsTest("red", "blue", "white",
                "black");
        assertTrue(
                result.hasKey("red") && result.hasKey("white") && !result.hasKey("blue"));
    }

    /**
     * Test for Size.
     */
    @Test
    public final void sizeTest1() {
        Map<String, String> result = this.createFromArgsTest("red", "blue", "white",
                "black", "good", "bad");
        int s1 = result.size();
        int s2 = 3;
        assertEquals(s2, s1);
    }

}
