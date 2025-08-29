import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.naturalnumber.NaturalNumber;
import components.naturalnumber.NaturalNumber2;

/**
 * JUnit test fixture for {@code NaturalNumber}'s constructors and kernel
 * methods.
 *
 * @author Put your name here
 *
 */
public abstract class NaturalNumberTest {

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @return the new number
     * @ensures constructorTest = 0
     */
    protected abstract NaturalNumber constructorTest();

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param i
     *            {@code int} to initialize from
     * @return the new number
     * @requires i >= 0
     * @ensures constructorTest = i
     */
    protected abstract NaturalNumber constructorTest(int i);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param s
     *            {@code String} to initialize from
     * @return the new number
     * @requires there exists n: NATURAL (s = TO_STRING(n))
     * @ensures s = TO_STRING(constructorTest)
     */
    protected abstract NaturalNumber constructorTest(String s);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param n
     *            {@code NaturalNumber} to initialize from
     * @return the new number
     * @ensures constructorTest = n
     */
    protected abstract NaturalNumber constructorTest(NaturalNumber n);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @return the new number
     * @ensures constructorRef = 0
     */
    protected abstract NaturalNumber constructorRef();

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param i
     *            {@code int} to initialize from
     * @return the new number
     * @requires i >= 0
     * @ensures constructorRef = i
     */
    protected abstract NaturalNumber constructorRef(int i);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param s
     *            {@code String} to initialize from
     * @return the new number
     * @requires there exists n: NATURAL (s = TO_STRING(n))
     * @ensures s = TO_STRING(constructorRef)
     */
    protected abstract NaturalNumber constructorRef(String s);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param n
     *            {@code NaturalNumber} to initialize from
     * @return the new number
     * @ensures constructorRef = n
     */
    protected abstract NaturalNumber constructorRef(NaturalNumber n);

    // TODO - add test cases for four constructors, multiplyBy10, divideBy10, isZero

    /**
     * Test for Constructor 1.
     */
    @Test
    public final void constructorTest1() {
        NaturalNumber test = this.constructorTest();
        NaturalNumber ref = this.constructorRef();

        assertTrue(test.compareTo(ref) == 0);
    }

    /**
     * Test for Constructor 2.
     */
    @Test
    public final void constructorTest2() {
        NaturalNumber test = this.constructorTest(52);
        NaturalNumber ref = this.constructorRef(52);

        assertTrue(test.compareTo(ref) == 0);
    }

    /**
     * Test for Constructor 3.
     */
    @Test
    public final void constructorTest3() {
        NaturalNumber n = new NaturalNumber2(583);
        NaturalNumber test = this.constructorTest(n);
        NaturalNumber ref = this.constructorRef(n);

        assertTrue(test.compareTo(ref) == 0 && n.compareTo(test) == 0);
    }

    /**
     * Test for Constructor 4.
     */
    @Test
    public final void constructorTest4() {
        NaturalNumber test = this.constructorTest("123");
        NaturalNumber ref = this.constructorRef("123");

        assertTrue(test.compareTo(ref) == 0);
    }

    /**
     * Test for Constructor Large.
     */
    @Test
    public final void constructorTest5() {
        NaturalNumber test = this.constructorTest("123123123123123123123123123");
        NaturalNumber ref = this.constructorRef("123123123123123123123123123");

        assertTrue(test.compareTo(ref) == 0);
    }

    /**
     * Test for multiplyBy10.
     */
    @Test
    public final void multiplyBy10Test1() {
        NaturalNumber test = this.constructorTest("123");
        NaturalNumber ref = this.constructorRef("123");

        test.multiplyBy10(5);
        ref.multiplyBy10(5);

        assertTrue(test.compareTo(ref) == 0);
    }

    /**
     * Test for divideBy10.
     */
    @Test
    public final void divideBy10Test1() {
        NaturalNumber test = this.constructorTest("321");
        NaturalNumber ref = this.constructorRef("321");

        int t = test.divideBy10();
        int r = ref.divideBy10();

        assertEquals(r, t);

        assertTrue(test.compareTo(ref) == 0);
    }

    /**
     * Test for isZero 1.
     */
    @Test
    public final void isZeroTest1() {
        NaturalNumber test = this.constructorTest("123");
        NaturalNumber ref = this.constructorRef("123");

        assertEquals(test.isZero(), ref.isZero());
    }

    /**
     * Test for isZero 2.
     */
    @Test
    public final void isZeroTest2() {
        NaturalNumber test = this.constructorTest();
        NaturalNumber ref = this.constructorRef();

        assertEquals(test.isZero(), ref.isZero());
    }
}
