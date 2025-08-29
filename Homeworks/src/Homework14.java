import components.binarytree.BinaryTree;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Put a short phrase describing the program here.
 *
 * @author Put your name here
 *
 */
public final class Homework14 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Homework14() {
    }

    /**
     * Returns whether {@code x} is in {@code t}.
     *
     * @param <T>
     *            type of {@code BinaryTree} labels
     * @param t
     *            the {@code BinaryTree} to be searched
     * @param x
     *            the label to be searched for
     * @return true if t contains x, false otherwise
     * @requires IS_BST(t)
     * @ensures isInTree = (x is in labels(t))
     */
    public static <T extends Comparable<T>> boolean isInTree(BinaryTree<T> t, T x) {
        BinaryTree<T> lt = t.newInstance();
        BinaryTree<T> rt = t.newInstance();

        boolean result = false;

        if (t.height() != 0) {
            T r = t.disassemble(lt, rt);
            int c = r.compareTo(x);
            if (c == 0) {
                result = true;
            } else if (c > 0) {
                result = isInTree(rt, x);
            } else {
                result = isInTree(lt, x);
            }
            t.assemble(r, lt, rt);
        }
        return result;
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
