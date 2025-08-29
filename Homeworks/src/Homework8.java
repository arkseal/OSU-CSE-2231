import components.queue.Queue;
import components.queue.Queue1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Put a short phrase describing the program here.
 *
 * @author Aarush Katta
 *
 */
public final class Homework8 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Homework8() {
    }

    /**
     * Finds {@code x} in {@code q} and, if such exists, moves it to the front
     * of {@code q}.
     *
     * @param <T>
     *            type of {@code Queue} entries
     * @param q
     *            the {@code Queue} to be searched
     * @param x
     *            the entry to be searched for
     * @updates q
     * @ensures <pre>
     * perms(q, #q)  and
     * if <x> is substring of q
     *  then <x> is prefix of q
     * </pre>
     */
    private static <T> void moveToFront(Queue<T> q, T x) {
        Queue<T> q2 = new Queue1L<T>();
        boolean found = false;

        while (q.length() > 0) {
            T ele = q.dequeue();
            if (!found && x.equals(ele)) {
                found = true;
            } else {
                q2.enqueue(ele);
            }
        }

        if (found) {
            q.enqueue(x);
        }

        while (q2.length() > 0) {
            q.enqueue(q2.dequeue());
        }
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
