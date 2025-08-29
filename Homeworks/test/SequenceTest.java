import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.sequence.Sequence;

/**
 * JUnit test fixture for {@code Sequence<String>}'s constructor and kernel
 * methods.
 *
 * @author Aarush Katta
 *
 */
public abstract class SequenceTest {

    /**
     * Invokes the appropriate {@code Sequence} constructor for the
     * implementation under test and returns the result.
     *
     * @return the new sequence
     * @ensures constructorTest = <>
     */
    protected abstract Sequence<String> constructorTest();

    /**
     * Invokes the appropriate {@code Sequence} constructor for the reference
     * implementation and returns the result.
     *
     * @return the new sequence
     * @ensures constructorRef = <>
     */
    protected abstract Sequence<String> constructorRef();

    /**
     *
     * Creates and returns a {@code Sequence<String>} of the implementation
     * under test type with the given entries.
     *
     * @param args
     *            the entries for the sequence
     * @return the constructed sequence
     * @ensures createFromArgsTest = [entries in args]
     */
    private Sequence<String> createFromArgsTest(String... args) {
        Sequence<String> sequence = this.constructorTest();
        for (String s : args) {
            sequence.add(sequence.length(), s);
        }
        return sequence;
    }

    /**
     *
     * Creates and returns a {@code Sequence<String>} of the reference
     * implementation type with the given entries.
     *
     * @param args
     *            the entries for the sequence
     * @return the constructed sequence
     * @ensures createFromArgsRef = [entries in args]
     */
    private Sequence<String> createFromArgsRef(String... args) {
        Sequence<String> sequence = this.constructorRef();
        for (String s : args) {
            sequence.add(sequence.length(), s);
        }
        return sequence;
    }

    /**
     * Test for Constructor.
     */
    @Test
    public void constructorTest1() {
        Sequence<String> result = this.constructorTest();
        Sequence<String> expected = this.constructorRef();
        assertEquals(expected, result);
    }

    /**
     * Test for Add.
     */
    @Test
    public void addTest1() {
        Sequence<String> result = this.createFromArgsTest("a", "b");
        Sequence<String> expected = this.createFromArgsRef("a", "b", "c");

        result.add(2, "c");

        assertEquals(expected, result);
    }

    /**
     * Test for Remove.
     */
    @Test
    public void removeTest1() {
        Sequence<String> result = this.createFromArgsTest("a", "b", "c");
        Sequence<String> expected = this.createFromArgsRef("a", "c");

        String r = result.remove(1);

        assertEquals(expected, result);
        assertEquals("b", r);
    }

    /**
     * Test for Length.
     */
    @Test
    public void lengthTest1() {
        Sequence<String> result = this.createFromArgsTest("a", "b", "c");
        Sequence<String> expected = this.createFromArgsRef("a", "b", "c");

        int rl = result.length();
        int el = 3;

        assertEquals(expected, result);
        assertEquals(el, rl);
    }
}
