import java.util.Iterator;

import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 * {@code WaitingLine} represented as a {@code Sequence} of entries, with
 * implementations of primary methods.
 *
 * @author Aarush Katta
 * @author Aarnav Bhagwan
 *
 * @param <T>
 *            type of {@code WaitingLine} entries
 * @correspondence this = $this.entries
 */
public class WaitingLine1<T> extends WaitingLineSecondary<T> {

    /*
     * Private members --------------------------------------------------------
     */

    /**
     * Entries included in {@code this}.
     */
    private Sequence<T> entries;

    /**
     * length of WaitingLine<T>.
     */
    private int length;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        this.entries = new Sequence1L<T>();
        this.length = 0;
    }

    /*
     * Constructor ------------------------------------------------------------
     */

    /**
     * No-argument constructor.
     */
    public WaitingLine1() {
        this.createNewRep();
    }

    /*
     * Standard methods -------------------------------------------------------
     */

    @SuppressWarnings("unchecked")
    @Override
    public final WaitingLine1<T> newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(WaitingLine<T> source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof WaitingLine1<?>
                : "" + "Violation of: source is of dynamic type WaitingLineSecondary<?>";
        /*
         * This cast cannot fail since the assert above would have stopped
         * execution in that case: source must be of dynamic type Queue3<?>, and
         * the ? must be T or the call would not have compiled.
         */
        WaitingLine1<T> localSource = (WaitingLine1<T>) source;
        this.entries = localSource.entries;

        localSource.createNewRep();
    }

    /**
     * Kernel methods.
     */

    /**
     * Adds {@code x} to the end of {@code this} if {@code this} does not
     * contain {@code x}.
     *
     * @param x
     *            the entry to be added
     * @aliases reference {@code x}
     * @updates {@code this}
     * @requires {@code this does not contain x}
     * @ensures {@code this = #this * <x>}
     */
    @Override
    public void addLine(T x) {
        this.entries.add(this.length, x);
        this.length++;
    }

    /**
     * Removes {@code x} from the front of {@code this}.
     *
     * @return the entry removed
     * @updates {@code this}
     * @requires {@code this /= <>}
     * @ensures {@code #this = <removeFrontLine> * this}
     */
    @Override
    public T removeFrontLine() {
        T x = this.entries.remove(0);
        this.length--;
        return x;
    }

    /**
     * Reports the front of {@code this}.
     *
     * @return the front entry of {@code this}
     * @aliases reference returned by {@code frontLine}
     * @requires {@code this /= <>}
     * @ensures {@code <frontLine> is prefix of this}
     */
    @Override
    public T frontLine() {
        Iterator<T> it = this.iterator();
        return it.next();
    }

    /**
     * Reports length of {@code this}.
     *
     * @return the length of {@code this}
     * @ensures lengthOfLine = |this|
     */
    @Override
    public int lengthOfLine() {
        return this.length;
    }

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
        int pos = 0;
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            T tmp = it.next();
            pos++;
            if (tmp.equals(x)) {
                break;
            }
        }
        return pos;
    }

    /**
     * Iterator.
     */
    @Override
    public Iterator<T> iterator() {
        return this.entries.iterator();
    }

    /**
     * Other methods.
     */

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
        T entry = this.entries.replaceEntry(pos, x);
        return entry;
    }
}
