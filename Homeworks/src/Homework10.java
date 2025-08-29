import components.naturalnumber.NaturalNumber;
import components.naturalnumber.NaturalNumber1L;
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
public final class Homework10 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Homework10() {
    }

    /**
     * Computes {@code a} mod {@code b} as % should have been defined to work.
     *
     * @param a
     *            the number being reduced
     * @param b
     *            the modulus
     * @return the result of a mod b, which satisfies 0 <= {@code mod} < b
     * @requires b > 0
     * @ensures <pre>
     * 0 <= mod  and  mod < b  and
     * there exists k: integer (a = k * b + mod)
     * </pre>
     */
    public static int mod(int a, int b) {
        assert b > 0 : "Violation of: b > 0";

        int ans = a % b;
        if (a < 0 && ans != 0) {
            ans = ans + b;
        }
        return ans;
    }

    /**
     * Computes {@code a} mod {@code b} but with {@code a}'s digits reversed.
     *
     * @param a
     *            the number being reduced
     * @param b
     *            the modulus
     * @return the result of a mod b, with a's digits reversed, which satisfies
     *         0 <= {@code mod} < b
     * @requires b > 0
     * @ensures <pre>
     * 0 <= mod  and  mod < b  and
     * there exists k: integer (a = k * b + mod)
     * </pre>
     */
    public static int mod2(int a, int b) {
        assert b > 0 : "Violation of: b > 0";

        int n = a;
        if (a < 0) {
            n *= -1;
        }
        NaturalNumber n1 = new NaturalNumber1L(n);
        NaturalNumber n2 = new NaturalNumber1L();

        while (!n1.isZero()) {
            n2.multiplyBy10(n1.divideBy10());
        }

        NaturalNumber n3 = new NaturalNumber1L(b);

        return n2.divide(n3).toInt();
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
