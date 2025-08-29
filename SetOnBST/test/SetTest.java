import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.set.Set;

/**
 * JUnit test fixture for {@code Set<String>}'s constructor and kernel methods.
 *
 * @author Aarush Katta and Aarnav Bhagwan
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

    // TODO - add test cases for constructor, add, remove, removeAny, contains, and size
    /**
     * Test for Constructor.
     */
    @Test
    public final void constructorTest1() {
        Set<String> test = this.createFromArgsTest();
        Set<String> ref = this.createFromArgsRef();

        assertEquals(ref, test);
    }

    /**
     * Test for add on empty set.
     */
    @Test
    public final void addTest1() {
        Set<String> test = this.createFromArgsTest();
        Set<String> ref = this.createFromArgsRef();

        test.add("hello");
        ref.add("hello");

        assertEquals(ref, test);
    }

    /**
     * Test for add on non-empty set.
     */
    @Test
    public final void addTest2() {
        Set<String> test = this.createFromArgsTest("hello", "world", "foo", "bar");
        Set<String> ref = this.createFromArgsRef("hello", "world", "foo", "bar");

        test.add("test");
        ref.add("test");

        assertEquals(ref, test);
    }

    /**
     * Test for remove with only one element.
     */
    @Test
    public final void removeTest1() {
        Set<String> test = this.createFromArgsTest("hello");
        Set<String> ref = this.createFromArgsRef("hello");

        String removedTest = test.remove("hello");
        String removedRef = ref.remove("hello");

        assertEquals(ref, test);
        assertEquals(removedRef, removedTest);
    }

    /**
     * Test for remove with multiple elements.
     */
    @Test
    public final void removeTest2() {
        Set<String> test = this.createFromArgsTest("hello", "world", "foo", "bar");
        Set<String> ref = this.createFromArgsRef("hello", "world", "foo", "bar");

        String removedTest = test.remove("hello");
        String removedRef = ref.remove("hello");

        assertEquals(ref, test);
        assertEquals(removedRef, removedTest);
    }

    /**
     * Test for removeAny with only one element.
     */
    @Test
    public final void removeAnyTest1() {
        Set<String> test = this.createFromArgsTest("hello");
        Set<String> ref = this.createFromArgsRef("hello");

        String removedTest = test.removeAny();
        boolean isInRef = ref.contains(removedTest);
        String removedRef = ref.removeAny();

        assertEquals(ref, test);
        assertEquals(true, isInRef);
        assertEquals(removedRef, removedTest);
    }

    /**
     * Test for removeAny with multiple elements.
     */
    @Test
    public final void removeAnyTest2() {
        Set<String> test = this.createFromArgsTest("hello", "world", "foo", "bar");
        Set<String> ref = this.createFromArgsRef("hello", "world", "foo", "bar");

        String removedTest = test.removeAny();
        boolean isInRef = ref.contains(removedTest);
        String removedRef = ref.remove(removedTest);

        assertEquals(ref, test);
        assertEquals(true, isInRef);
        assertEquals(removedRef, removedTest);
    }

    /**
     * Test for contains on empty set (false).
     */
    @Test
    public final void containsTest1() {
        Set<String> test = this.createFromArgsTest();
        Set<String> ref = this.createFromArgsRef();

        boolean containsTest = test.contains("test");
        boolean containsRef = ref.contains("test");

        assertEquals(ref, test);
        assertEquals(containsRef, containsTest);
    }

    /**
     * Test for contains on non-empty set (true).
     */
    @Test
    public final void containsTest2() {
        Set<String> test = this.createFromArgsTest("hello", "world", "foo", "bar");
        Set<String> ref = this.createFromArgsRef("hello", "world", "foo", "bar");

        boolean containsTest = test.contains("foo");
        boolean containsRef = ref.contains("foo");

        assertEquals(ref, test);
        assertEquals(containsRef, containsTest);
    }

    /**
     * Test for contains on non-empty set (false).
     */
    @Test
    public final void containsTest3() {
        Set<String> test = this.createFromArgsTest("hello", "world", "foo", "bar");
        Set<String> ref = this.createFromArgsRef("hello", "world", "foo", "bar");

        boolean containsTest = test.contains("test");
        boolean containsRef = ref.contains("test");

        assertEquals(ref, test);
        assertEquals(containsRef, containsTest);
    }

    /**
     * Test for size on empty set.
     */
    @Test
    public final void sizeTest1() {
        Set<String> test = this.createFromArgsTest();
        Set<String> ref = this.createFromArgsRef();

        assertEquals(ref, test);
        assertEquals(ref.size(), test.size());
    }

    /**
     * Test for size on non-empty set.
     */
    @Test
    public final void sizeTest2() {
        Set<String> test = this.createFromArgsTest("hello", "world", "foo", "bar");
        Set<String> ref = this.createFromArgsRef("hello", "world", "foo", "bar");

        assertEquals(ref, test);
        assertEquals(ref.size(), test.size());
    }
}
