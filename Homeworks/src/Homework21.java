import components.sequence.Sequence;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.tree.Tree;

/**
 * Put a short phrase describing the program here.
 *
 * @author Put your name here
 *
 */
public final class Homework21 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Homework21() {
    }

    /**
     * Returns the size of the given {@code Tree<T>}.
     *
     * @param <T>
     *            the type of the {@code Tree} node labels
     * @param t
     *            the {@code Tree} whose size to return
     * @return the size of the given {@code Tree}
     * @ensures size = |t|
     */
    public static <T> int size(Tree<T> t) {
        int s = 0;
        Sequence<Tree<T>> st = t.newSequenceOfTree();

        if (t.height() > 0) {
            T root = t.disassemble(st);
            for (int i = 0; i < st.length(); i++) {
                s += size(st.entry(i));
            }
            s++;
            t.assemble(root, st);
        }
        return s;
    }

    /**
     * Returns the size of the given {@code Tree<T>}.
     *
     * @param <T>
     *            the type of the {@code Tree} node labels
     * @param t
     *            the {@code Tree} whose size to return
     * @return the size of the given {@code Tree}
     * @ensures size = |t|
     */
    public static <T> int sizeIterative(Tree<T> t) {
        int s = 0;
        for (T item : t) {
            s++;
        }
        return s;
    }

    /**
     * Returns the height of the given {@code Tree<T>}.
     *
     * @param <T>
     *            the type of the {@code Tree} node labels
     * @param t
     *            the {@code Tree} whose height to return
     * @return the height of the given {@code Tree}
     * @ensures height = ht(t)
     */
    public static <T> int height(Tree<T> t) {
        int h = 0;
        int max = 0;
        Sequence<Tree<T>> st = t.newSequenceOfTree();

        if (t.size() > 0) {
            T root = t.disassemble(st);

            for (Tree<T> x : st) {
                int tmp = height(x);
                if (tmp > max) {
                    max = tmp;
                }
            }

            h = max + 1;
            t.assemble(root, st);
        }
        return h;
    }

    /**
     * Returns the largest integer in the given {@code Tree<Integer>}.
     *
     * @param t
     *            the {@code Tree<Integer>} whose largest integer to return
     * @return the largest integer in the given {@code Tree<Integer>}
     * @requires |t| > 0
     * @ensures <pre>
     * max is in labels(t)  and
     * for all i: integer where (i is in labels(t)) (i <= max)
     * </pre>
     */
    public static int max(Tree<Integer> t) {
        int m = 0;
        Sequence<Tree<Integer>> st = t.newSequenceOfTree();

        if (t.height() > 0) {
            int root = t.disassemble(st);
            for (int i = 0; i < st.length(); i++) {
                int tmp = max(st.entry(i));
                if (tmp > m) {
                    m = tmp;
                }
            }
            if (root > m) {
                m = root;
            }
            t.assemble(root, st);
        }

        return m;
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();
        /*
         * Put your main program code here
         */
        /*
         * Close input and output streams
         */
        in.close();
        out.close();
    }

}
