import java.util.Iterator;

/**
 * Layered implementations of secondary methods for {@code WaitingLine}.
 *
 * @author Aarush Katta
 * @param <T>
 *            type of {@code WaitingLine} entries
 */
public abstract class WaitingLineSecondary<T> implements WaitingLine<T> {
    /*
     * Public members ---------------------------------------------------------
     */

    /*
     * Common methods (from Object) -------------------------------------------
     */

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof WaitingLine<?>)) {
            return false;
        }
        WaitingLine<?> q = (WaitingLine<?>) obj;
        if (this.lengthOfLine() != q.lengthOfLine()) {
            return false;
        }
        Iterator<T> it1 = this.iterator();
        Iterator<?> it2 = q.iterator();
        while (it1.hasNext()) {
            T x1 = it1.next();
            Object x2 = it2.next();
            if (!x1.equals(x2)) {
                return false;
            }
        }
        return true;
    }

    // CHECKSTYLE: ALLOW THIS METHOD TO BE OVERRIDDEN
    @Override
    public int hashCode() {
        final int samples = 2;
        final int a = 37;
        final int b = 17;
        int result = 0;
        /*
         * This code makes hashCode run in O(1) time. It works because of the
         * iterator order string specification, which guarantees that the (at
         * most) samples entries returned by the it.next() calls are the same
         * when the two Queues are equal.
         */
        int n = 0;
        Iterator<T> it = this.iterator();
        while (n < samples && it.hasNext()) {
            n++;
            T x = it.next();
            result = a * result + b * x.hashCode();
        }
        return result;
    }

    // CHECKSTYLE: ALLOW THIS METHOD TO BE OVERRIDDEN
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("<");
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            result.append(it.next());
            if (it.hasNext()) {
                result.append(",");
            }
        }
        result.append(">");
        return result.toString();
    }

    /*
     * Other non-kernel methods -----------------------------------------------
     */

    /**
     * Find the position of the {@code x} in {@code this}.
     *
     * @param x
     *            the entry being looked for
     * @return the position of the {@code x} in {@code this}
     * @requires {@code  this /= <>}
     * @ensures {@code position = position of customer in this}
     */
    @Override
    public int position(T x) {
        int len = this.lengthOfLine();
        int pos = 0;
        for (int i = 0; i < len; i++) {
            if (this.frontLine().equals(x)) {
                pos = i;
            }
            this.addLine(this.removeFrontLine());
        }
        return pos;
    }

    /**
     * Replaces the entry in {@code this} at position {@code pos} with {@code x}
     * , and returns the old entry.
     *
     * @param pos
     *            the position to replace
     * @param x
     *            the new entry at position {@code pos}
     * @return the old entry at position {@code pos}
     * @aliases reference {@code x}
     * @updates this
     * @clear x
     * @requires {@code  this /= <>, 0 <= pos and pos < |this|}
     * @ensures {@code this = #this[0, pos) * <x> * #this[pos+1, |#this|) and
     * <replaceEntry> = #this[pos, pos+1)}
     */
    @Override
    public T replaceEntry(int pos, T x) {
        T entry = null;
        int len = this.lengthOfLine();
        for (int i = 0; i < len; i++) {
            if (i == pos) {
                entry = this.removeFrontLine();
                this.addLine(x);
            } else {
                this.addLine(this.removeFrontLine());
            }
        }
        return entry;
    }
}
