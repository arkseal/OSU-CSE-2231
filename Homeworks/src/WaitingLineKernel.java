import components.standard.Standard;

/**
 * First-in-first-out (FIFO) waiting line component with primary methods.
 *
 * @author Aarush Katta
 * @param <T>
 *            type of {@code WaitingLineKernel} entries
 */
public interface WaitingLineKernel<T> extends Standard<WaitingLine<T>>, Iterable<T> {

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
    void addLine(T x);

    /**
     * Removes {@code x} from the front of {@code this}.
     *
     * @return the entry removed
     * @updates {@code this}
     * @requires {@code this /= <>}
     * @ensures {@code #this = <removeFrontLine> * this}
     */
    T removeFrontLine();

    /**
     * Reports the front of {@code this}.
     *
     * @return the front entry of {@code this}
     * @aliases reference returned by {@code frontLine}
     * @requires {@code this /= <>}
     * @ensures {@code <frontLine> is prefix of this}
     */
    T frontLine();

    /**
     * Reports length of {@code this}.
     *
     * @return the length of {@code this}
     * @ensures lengthOfLine = |this|
     */
    int lengthOfLine();
}
