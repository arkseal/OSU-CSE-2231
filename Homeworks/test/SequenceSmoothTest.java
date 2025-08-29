import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 * Sample JUnit test fixture for SequenceSmooth.
 *
 * @author Put your name here
 *
 */
public final class SequenceSmoothTest {

    /**
     * Constructs and returns a sequence of the integers provided as arguments.
     *
     * @param args
     *            0 or more integer arguments
     * @return the sequence of the given arguments
     * @ensures createFromArgs= [the sequence of integers in args]
     */
    private Sequence<Integer> createFromArgs(Integer... args) {
        Sequence<Integer> s = new Sequence1L<Integer>();
        for (Integer x : args) {
            s.add(s.length(), x);
        }
        return s;
    }

    /**
     * Test smooth with s1 = <2, 4, 6> and s2 = <-5, 12>.
     */
    @Test
    public void test1() {

        Sequence<Integer> seq1 = this.createFromArgs(2, 4, 6);
        Sequence<Integer> expectedSeq1 = this.createFromArgs(2, 4, 6);

        Sequence<Integer> seq2 = this.createFromArgs(-5, 12);
        Sequence<Integer> expectedSeq2 = this.createFromArgs(3, 5);

        SequenceSmooth.smooth(seq1, seq2);

        assertEquals(expectedSeq1, seq1);
        assertEquals(expectedSeq2, seq2);
    }

    /**
     * Test smooth with s1 = <7> and s2 = <13, 17, 11>.
     */
    @Test
    public void test2() {
        Sequence<Integer> seq1 = this.createFromArgs(7);
        Sequence<Integer> expectedSeq1 = this.createFromArgs(7);

        Sequence<Integer> seq2 = this.createFromArgs(13, 17, 11);
        Sequence<Integer> expectedSeq2 = this.createFromArgs();

        SequenceSmooth.smooth(seq1, seq2);

        assertEquals(expectedSeq1, seq1);
        assertEquals(expectedSeq2, seq2);
    }

    /**
     * Test smooth with s1 = <-3, -7, -10> and s2 = <2, 3, 4, -123>.
     */
    @Test
    public void test3() {
        Sequence<Integer> seq1 = this.createFromArgs(-3, -7, -10);
        Sequence<Integer> expectedSeq1 = this.createFromArgs(-3, -7, -10);

        Sequence<Integer> seq2 = this.createFromArgs(2, 3, 4, -123);
        Sequence<Integer> expectedSeq2 = this.createFromArgs(-5, -8);

        SequenceSmooth.smooth(seq1, seq2);

        assertEquals(expectedSeq1, seq1);
        assertEquals(expectedSeq2, seq2);
    }

    /**
     * Test smooth with s1 = <1, 5, 9, 10> and s2 = <3>.
     */
    @Test
    public void test4() {
        Sequence<Integer> seq1 = this.createFromArgs(1, 5, 9, 10);
        Sequence<Integer> expectedSeq1 = this.createFromArgs(1, 5, 9, 10);

        Sequence<Integer> seq2 = this.createFromArgs(3);
        Sequence<Integer> expectedSeq2 = this.createFromArgs(3, 7, 9);

        SequenceSmooth.smooth(seq1, seq2);

        assertEquals(expectedSeq1, seq1);
        assertEquals(expectedSeq2, seq2);
    }

    /**
     * Test smooth with s1 = <Integer.MAX_VALUE, Integer.MAX_VALUE - 1> and s2 =
     * <4, 5>.
     */
    @Test
    public void test5() {
        Sequence<Integer> seq1 = this.createFromArgs(Integer.MAX_VALUE,
                Integer.MAX_VALUE - 1);
        Sequence<Integer> expectedSeq1 = this.createFromArgs(Integer.MAX_VALUE,
                Integer.MAX_VALUE - 1);

        Sequence<Integer> seq2 = this.createFromArgs(4, 5);
        Sequence<Integer> expectedSeq2 = this.createFromArgs(Integer.MAX_VALUE - 1);

        SequenceSmooth.smooth(seq1, seq2);

        assertEquals(expectedSeq1, seq1);
        assertEquals(expectedSeq2, seq2);
    }

    /**
     * Test smooth with s1 = <1073741825, 1073741825> and s2 = <>.
     */
    @Test
    public void test6() {
        Sequence<Integer> seq1 = this.createFromArgs(1073741825, 1073741825);
        Sequence<Integer> expectedSeq1 = this.createFromArgs(1073741825, 1073741825);

        Sequence<Integer> seq2 = this.createFromArgs();
        Sequence<Integer> expectedSeq2 = this.createFromArgs(1073741825);

        SequenceSmooth.smooth(seq1, seq2);

        assertEquals(expectedSeq1, seq1);
        assertEquals(expectedSeq2, seq2);
    }

    /**
     * Test smooth with s1 = <1073741825, -1073741825> and s2 = <>.
     */
    @Test
    public void test7() {
        Sequence<Integer> seq1 = this.createFromArgs(1073741825, -1073741825);
        Sequence<Integer> expectedSeq1 = this.createFromArgs(1073741825, -1073741825);

        Sequence<Integer> seq2 = this.createFromArgs();
        Sequence<Integer> expectedSeq2 = this.createFromArgs(0);

        SequenceSmooth.smooth(seq1, seq2);

        assertEquals(expectedSeq1, seq1);
        assertEquals(expectedSeq2, seq2);
    }

    /**
     * Test smooth with s1 = <-1073741825, 1073741825> and s2 = <>.
     */
    @Test
    public void test8() {
        Sequence<Integer> seq1 = this.createFromArgs(-1073741825, 1073741825);
        Sequence<Integer> expectedSeq1 = this.createFromArgs(-1073741825, 1073741825);

        Sequence<Integer> seq2 = this.createFromArgs();
        Sequence<Integer> expectedSeq2 = this.createFromArgs(0);

        SequenceSmooth.smooth(seq1, seq2);

        assertEquals(expectedSeq1, seq1);
        assertEquals(expectedSeq2, seq2);
    }
}
