import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.map.Map;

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

    /**
     * Test for Constructor 1.
     */
    @Test
    public final void constructorTest1() {
        Map<String, String> test = this.createFromArgsTest();
        Map<String, String> ref = this.createFromArgsRef();

        assertEquals(ref.size(), test.size());
    }

    /**
     * Test for Constructor 2.
     */
    @Test
    public final void constructorTest2() {
        Map<String, String> test = this.createFromArgsTest("key1", "val1", "key2",
                "val2");
        Map<String, String> ref = this.createFromArgsRef("key1", "val1", "key2", "val2");

        assertEquals(ref.size(), test.size());
        assertEquals(ref.value("key1"), test.value("key1"));
        assertEquals(ref.value("key2"), test.value("key2"));
    }

    /**
     * Test for add 1.
     */
    @Test
    public final void addTest1() {
        Map<String, String> test = this.createFromArgsTest("key1", "val1", "key2",
                "val2");
        Map<String, String> ref = this.createFromArgsRef("key1", "val1", "key2", "val2");

        test.add("KEY3", "VAL3");
        ref.add("KEY3", "VAL3");

        assertEquals(ref.size(), test.size());
        assertEquals(ref.value("KEY3"), test.value("KEY3"));
    }

    /**
     * Test for remove 1.
     */
    @Test
    public final void removeTest1() {
        Map<String, String> test = this.createFromArgsTest("key1", "val1", "key2",
                "val2");
        Map<String, String> ref = this.createFromArgsRef("key2", "val2");

        test.remove("key1");

        assertEquals(test, ref);
    }

    /**
     * Test for removeAny 1.
     */
    @Test
    public final void removeAnyTest1() {
        Map<String, String> test = this.createFromArgsTest("key1", "val1");
        Map<String, String> ref = this.createFromArgsRef();

        test.removeAny();
        assertEquals(test, ref);

    }

    /**
     * Test for value 1.
     */
    @Test
    public final void valueTest1() {
        Map<String, String> test = this.createFromArgsTest("key1", "val1", "key2", "val2",
                "key3", "val3");
        Map<String, String> ref = this.createFromArgsRef("key1", "val1", "key2", "val2",
                "key3", "val3");

        assertEquals(ref.value("key1"), test.value("key1"));
        assertEquals(ref.value("key2"), test.value("key2"));
        assertEquals(ref.value("key3"), test.value("key3"));
    }

    /**
     * Test for hasKey 1.
     */
    @Test
    public final void hasKeyTest1() {
        Map<String, String> test = this.createFromArgsTest("key1", "val1", "key2",
                "val2");

        assertEquals(true, test.hasKey("key1"));
    }

    /**
     * Test for hasKey 2.
     */
    @Test
    public final void hasKeyTest2() {
        Map<String, String> test = this.createFromArgsTest("key1", "val1", "key2",
                "val2");

        assertEquals(false, test.hasKey("key3"));
    }

    /**
     * Test for size 1.
     */
    @Test
    public final void sizeTest1() {
        Map<String, String> test = this.createFromArgsTest("key1", "val1", "key2", "val2",
                "key3", "val3", "key4", "val4");
        Map<String, String> ref = this.createFromArgsRef("key1", "val1", "key2", "val2",
                "key3", "val3", "key4", "val4");

        assertEquals(ref.size(), test.size());
    }
}
