import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.statement.Statement;
import components.statement.StatementKernel.Condition;

/**
 * Put a short phrase describing the program here.
 *
 * @author Put your name here
 *
 */
public final class Homework22 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Homework22() {
    }

    /**
     * Reports the number of calls to primitive instructions (move, turnleft,
     * turnright, infect, skip) in a given {@code Statement}.
     *
     * @param s
     *            the {@code Statement}
     * @return the number of calls to primitive instructions in {@code s}
     * @ensures <pre>
     * countOfPrimitiveCalls =
     *  [number of calls to primitive instructions in s]
     * </pre>
     */
    public static int countOfPrimitiveCalls(Statement s) {
        int count = 0;
        switch (s.kind()) {
            case BLOCK: {
                /*
                 * Add up the number of calls to primitive instructions in each
                 * nested statement in the BLOCK.
                 */

                for (int i = 0; i < s.lengthOfBlock(); i++) {
                    Statement ns = s.removeFromBlock(i);

                    count += countOfPrimitiveCalls(ns);

                    s.addToBlock(i, ns);
                }

                break;
            }
            case IF: {
                /*
                 * Find the number of calls to primitive instructions in the
                 * body of the IF.
                 */

                Statement ns = s.newInstance();
                Condition c = s.disassembleIf(ns);

                count = countOfPrimitiveCalls(ns);

                s.assembleIf(c, ns);
                break;
            }
            case IF_ELSE: {
                /*
                 * Add up the number of calls to primitive instructions in the
                 * "then" and "else" bodies of the IF_ELSE.
                 */

                Statement ts = s.newInstance();
                Statement es = s.newInstance();
                Condition c = s.disassembleIfElse(ts, es);

                count = countOfPrimitiveCalls(ts) + countOfPrimitiveCalls(es);

                s.assembleIfElse(c, ts, es);
                break;
            }
            case WHILE: {
                /*
                 * Find the number of calls to primitive instructions in the
                 * body of the WHILE.
                 */

                Statement ns = s.newInstance();
                Condition c = s.disassembleWhile(ns);

                count = countOfPrimitiveCalls(ns);

                s.assembleWhile(c, ns);
                break;
            }
            case CALL: {
                /*
                 * This is a leaf: the count can only be 1 or 0. Determine
                 * whether this is a call to a primitive instruction or not.
                 */

                String inst = s.disassembleCall();
                if (inst.equals("turnright") || inst.equals("turnleft")
                        || inst.equals("move") || inst.equals("infect")
                        || inst.equals("skip")) {
                    count++;
                }

                s.assembleCall(inst);
                break;
            }
            default: {
                break;
            }
        }
        return count;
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
