import static org.junit.Assert.assertEquals;

import java.util.Comparator;

import org.junit.Test;

import components.sortingmachine.SortingMachine;

/**
 * JUnit test fixture for {@code SortingMachine<String>}'s constructor and
 * kernel methods.
 *
 * @author Put your name here
 *
 */
public abstract class SortingMachineTest {

    /**
     * Invokes the appropriate {@code SortingMachine} constructor for the
     * implementation under test and returns the result.
     *
     * @param order
     *            the {@code Comparator} defining the order for {@code String}
     * @return the new {@code SortingMachine}
     * @requires IS_TOTAL_PREORDER([relation computed by order.compare method])
     * @ensures constructorTest = (true, order, {})
     */
    protected abstract SortingMachine<String> constructorTest(Comparator<String> order);

    /**
     * Invokes the appropriate {@code SortingMachine} constructor for the
     * reference implementation and returns the result.
     *
     * @param order
     *            the {@code Comparator} defining the order for {@code String}
     * @return the new {@code SortingMachine}
     * @requires IS_TOTAL_PREORDER([relation computed by order.compare method])
     * @ensures constructorRef = (true, order, {})
     */
    protected abstract SortingMachine<String> constructorRef(Comparator<String> order);

    /**
     *
     * Creates and returns a {@code SortingMachine<String>} of the
     * implementation under test type with the given entries and mode.
     *
     * @param order
     *            the {@code Comparator} defining the order for {@code String}
     * @param insertionMode
     *            flag indicating the machine mode
     * @param args
     *            the entries for the {@code SortingMachine}
     * @return the constructed {@code SortingMachine}
     * @requires IS_TOTAL_PREORDER([relation computed by order.compare method])
     * @ensures <pre>
     * createFromArgsTest = (insertionMode, order, [multiset of entries in args])
     * </pre>
     */
    private SortingMachine<String> createFromArgsTest(Comparator<String> order,
            boolean insertionMode, String... args) {
        SortingMachine<String> sm = this.constructorTest(order);
        for (int i = 0; i < args.length; i++) {
            sm.add(args[i]);
        }
        if (!insertionMode) {
            sm.changeToExtractionMode();
        }
        return sm;
    }

    /**
     *
     * Creates and returns a {@code SortingMachine<String>} of the reference
     * implementation type with the given entries and mode.
     *
     * @param order
     *            the {@code Comparator} defining the order for {@code String}
     * @param insertionMode
     *            flag indicating the machine mode
     * @param args
     *            the entries for the {@code SortingMachine}
     * @return the constructed {@code SortingMachine}
     * @requires IS_TOTAL_PREORDER([relation computed by order.compare method])
     * @ensures <pre>
     * createFromArgsRef = (insertionMode, order, [multiset of entries in args])
     * </pre>
     */
    private SortingMachine<String> createFromArgsRef(Comparator<String> order,
            boolean insertionMode, String... args) {
        SortingMachine<String> sm = this.constructorRef(order);
        for (int i = 0; i < args.length; i++) {
            sm.add(args[i]);
        }
        if (!insertionMode) {
            sm.changeToExtractionMode();
        }
        return sm;
    }

    /**
     * Comparator<String> implementation to be used in all test cases. Compare
     * {@code String}s in lexicographic order.
     */
    private static final class StringLT implements Comparator<String> {

        @Override
        public int compare(String s1, String s2) {
            return s1.compareToIgnoreCase(s2);
        }

    }

    /**
     * Comparator instance to be used in all test cases.
     */
    private static final StringLT ORDER = new StringLT();

    /**
     * Test for Constructor.
     */
    @Test
    public final void constructorTest1() {
        SortingMachine<String> m = this.constructorTest(ORDER);
        SortingMachine<String> mExpected = this.constructorRef(ORDER);

        assertEquals(mExpected, m);
    }

    /**
     * Test for add on empty.
     */
    @Test
    public final void addTest1() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true);
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, true, "green");

        m.add("green");

        assertEquals(mExpected, m);
    }

    /**
     * Test for add on non-empty.
     */
    @Test
    public final void addTest2() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true, "test", "hello",
                "world");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, true, "test",
                "hello", "world", "green");

        m.add("green");

        assertEquals(mExpected, m);
    }

    /**
     * Test for changeToExtractionMode on empty.
     */
    @Test
    public final void changeToExtractionModeTest1() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true);
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false);

        m.changeToExtractionMode();

        assertEquals(mExpected, m);
    }

    /**
     * Test for changeToExtractionMode on non-empty.
     */
    @Test
    public final void changeToExtractionModeTest2() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true, "test", "hello",
                "world");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false, "test",
                "hello", "world");

        m.changeToExtractionMode();

        assertEquals(mExpected, m);
    }

    /**
     * Test for removeFirst on non-empty single.
     */
    @Test
    public final void removeFirstTest1() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, false, "test");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false);

        String removed = m.removeFirst();

        assertEquals(mExpected, m);
        assertEquals("test", removed);
    }

    /**
     * Test for removeFirst on non-empty multiple.
     */
    @Test
    public final void removeFirstTest2() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, false, "test", "hello",
                "world");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false, "test",
                "hello", "world");

        String removed = m.removeFirst();
        String removedExpected = mExpected.removeFirst();

        assertEquals(mExpected, m);
        assertEquals(removedExpected, removed);
    }

    /**
     * Test for isInInsertionMode on empty true.
     */
    @Test
    public final void isInInsertionModeTest1() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true);
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, true);

        boolean insert = m.isInInsertionMode();

        assertEquals(mExpected, m);
        assertEquals(true, insert);
    }

    /**
     * Test for isInInsertionMode on empty false.
     */
    @Test
    public final void isInInsertionModeTest2() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, false);
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false);

        boolean insert = m.isInInsertionMode();

        assertEquals(mExpected, m);
        assertEquals(false, insert);
    }

    /**
     * Test for isInInsertionMode on non-empty true.
     */
    @Test
    public final void isInInsertionModeTest3() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true, "test", "hello",
                "world");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, true, "test",
                "hello", "world");

        boolean insert = m.isInInsertionMode();

        assertEquals(mExpected, m);
        assertEquals(true, insert);
    }

    /**
     * Test for isInInsertionMode on non-empty false.
     */
    @Test
    public final void isInInsertionModeTest4() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, false, "test", "hello",
                "world");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false, "test",
                "hello", "world");

        boolean insert = m.isInInsertionMode();

        assertEquals(mExpected, m);
        assertEquals(false, insert);
    }

    /**
     * Test for order on empty insertionMode true.
     */
    @Test
    public final void orderTest1() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true);
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, true);

        Comparator<String> order = m.order();

        assertEquals(mExpected, m);
        assertEquals(ORDER, order);
    }

    /**
     * Test for order on empty insertionMode false.
     */
    @Test
    public final void orderTest2() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, false);
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false);

        Comparator<String> order = m.order();

        assertEquals(mExpected, m);
        assertEquals(ORDER, order);
    }

    /**
     * Test for order on non-empty insertionMode true.
     */
    @Test
    public final void orderTest3() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true, "test", "hello",
                "world");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, true, "test",
                "hello", "world");

        Comparator<String> order = m.order();

        assertEquals(mExpected, m);
        assertEquals(ORDER, order);
    }

    /**
     * Test for order on non-empty insertionMode false.
     */
    @Test
    public final void orderTest4() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, false, "test", "hello",
                "world");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false, "test",
                "hello", "world");

        Comparator<String> order = m.order();

        assertEquals(mExpected, m);
        assertEquals(ORDER, order);
    }

    /**
     * Test for size on empty insertionMode true.
     */
    @Test
    public final void sizeTest1() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true);
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, true);

        int size = m.size();

        assertEquals(mExpected, m);
        assertEquals(0, size);
    }

    /**
     * Test for size on empty insertionMode false.
     */
    @Test
    public final void sizeTest2() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, false);
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false);

        int size = m.size();

        assertEquals(mExpected, m);
        assertEquals(0, size);
    }

    /**
     * Test for size on non-empty single insertionMode true.
     */
    @Test
    public final void sizeTest3() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true, "test");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, true, "test");

        int size = m.size();

        assertEquals(mExpected, m);
        assertEquals(1, size);
    }

    /**
     * Test for size on non-empty single insertionMode false.
     */
    @Test
    public final void sizeTest4() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, false, "test");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false, "test");

        int size = m.size();

        assertEquals(mExpected, m);
        assertEquals(1, size);
    }

    /**
     * Test for size on non-empty multiple insertionMode true.
     */
    @Test
    public final void sizeTest5() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, true, "test", "hello",
                "world");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, true, "test",
                "hello", "world");

        int size = m.size();

        assertEquals(mExpected, m);
        assertEquals(3, size);
    }

    /**
     * Test for size on non-empty multiple insertionMode false.
     */
    @Test
    public final void sizeTest6() {
        SortingMachine<String> m = this.createFromArgsTest(ORDER, false, "test", "hello",
                "world");
        SortingMachine<String> mExpected = this.createFromArgsRef(ORDER, false, "test",
                "hello", "world");

        int size = m.size();

        assertEquals(mExpected, m);
        assertEquals(3, size);
    }
}
