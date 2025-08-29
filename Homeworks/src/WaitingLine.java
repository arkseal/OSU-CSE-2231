/**
 * {@code WaitingLineKernel} enhanced with secondary methods.
 *
 * @author Aarush Katta
 * @param <T>
 *            type of {@code WaitingLine} entries
 */
public interface WaitingLine<T> extends WaitingLineKernel<T> {
    /**
     * Find the position of the {@code x} in {@code this}.
     *
     * @param x
     *            the entry being looked for
     * @return the position of the {@code x} in {@code this}
     * @requires {@code  this /= <>}
     * @ensures {@code position = position of customer in this}
     */
    int position(T x);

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
    T replaceEntry(int pos, T x);
}
