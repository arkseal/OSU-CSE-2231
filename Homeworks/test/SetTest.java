import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.set.Set;

/**
 * JUnit test fixture for {@code Set<String>}'s constructor and kernel methods.
 *
 * @author Aarush Katta
 *
 */
public abstract class SetTest {

    /**
     * Invokes the appropriate {@code Set} constructor and returns the result.
     *
     * @return the new set
     * @ensures constructorTest = {}
     */
    protected abstract Set<String> constructorTest();

    /**
     * Invokes the appropriate {@code Set} constructor and returns the result.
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
     * Test for Constructor.
     */
    @Test
    public void constructorTest1() {
        Set<String> result = this.constructorTest();
        Set<String> expected = this.constructorRef();

        assertEquals(expected, result);
    }

    /**
     * Test for Add.
     */
    @Test
    public void addTest1() {
        Set<String> result = this.createFromArgsTest("b", "c");
        Set<String> expected = this.createFromArgsRef("a", "b", "c");

        result.add("a");

        assertEquals(expected, result);
    }

    /**
     * Test for Remove.
     */
    @Test
    public void removeTest1() {
        Set<String> result = this.createFromArgsTest("a", "b", "c");
        Set<String> expected = this.createFromArgsRef("a", "c");

        String r = result.remove("b");

        assertEquals(expected, result);
        assertEquals("b", r);
    }

    /**
     * Test for RemoveAny.
     */
    @Test
    public void removeAnyTest1() {
        Set<String> result = this.createFromArgsTest("a", "b", "c");
        Set<String> expected = this.createFromArgsRef("a", "b", "c");

        String r = result.removeAny();

        assertTrue(expected.contains(r));
        assertTrue(expected.size() == result.size() + 1);
    }

    /**
     * Test for Contains.
     */
    @Test
    public void containsTest1() {
        Set<String> result = this.createFromArgsTest("a", "b", "c");
        Set<String> expected = this.createFromArgsRef("a", "b", "c");

        String s = "a";

        assertTrue(expected.contains(s));
        assertTrue(result.contains(s));
    }

    /**
     * Test for Size.
     */
    @Test
    public void sizeTest1() {
        Set<String> result = this.createFromArgsTest("a", "b", "c");
        Set<String> expected = this.createFromArgsRef("a", "b", "c");

        int rl = result.size();
        int el = expected.size();

        assertEquals(expected, result);
        assertEquals(el, rl);
    }
}
