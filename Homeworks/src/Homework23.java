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
public final class Homework23 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Homework23() {
    }

    /**
     * Refactors the given {@code Statement} so that every IF_ELSE statement
     * with a negated condition (NEXT_IS_NOT_EMPTY, NEXT_IS_NOT_ENEMY,
     * NEXT_IS_NOT_FRIEND, NEXT_IS_NOT_WALL) is replaced by an equivalent
     * IF_ELSE with the opposite condition and the "then" and "else" BLOCKs
     * switched. Every other statement is left unmodified.
     *
     * @param s
     *            the {@code Statement}
     * @updates s
     * @ensures <pre>
     * s = [#s refactored so that IF_ELSE statements with "not"
     *   conditions are simplified so the "not" is removed]
     * </pre>
     */
    public static void simplifyIfElse(Statement s) {
        switch (s.kind()) {
            case BLOCK: {
                for (int i = 0; i < s.lengthOfBlock(); i++) {
                    Statement ns = s.removeFromBlock(i);

                    simplifyIfElse(ns);

                    s.addToBlock(i, ns);
                }
                break;
            }
            case IF: {
                Statement ns = s.newInstance();
                Condition c = s.disassembleIf(ns);

                simplifyIfElse(ns);

                s.assembleIf(c, ns);
                break;
            }
            case IF_ELSE: {
                Statement ts = s.newInstance();
                Statement es = s.newInstance();
                Condition c = s.disassembleIfElse(ts, es);

                simplifyIfElse(ts);
                simplifyIfElse(es);

                boolean flip = true;
                switch (c) {
                    case NEXT_IS_NOT_EMPTY: {
                        c = Condition.NEXT_IS_EMPTY;
                        break;
                    }
                    case NEXT_IS_NOT_ENEMY: {
                        c = Condition.NEXT_IS_ENEMY;
                        break;
                    }
                    case NEXT_IS_NOT_FRIEND: {
                        c = Condition.NEXT_IS_FRIEND;
                        break;
                    }
                    case NEXT_IS_NOT_WALL: {
                        c = Condition.NEXT_IS_WALL;
                        break;
                    }
                    default: {
                        flip = false;
                        break;
                    }
                }

                if (flip) {
                    s.assembleIfElse(c, es, ts);
                } else {
                    s.assembleIfElse(c, ts, es);
                }
                break;
            }
            case WHILE: {
                Statement ns = s.newInstance();
                Condition c = s.disassembleWhile(ns);

                s.assembleWhile(c, ns);
                break;
            }
            case CALL: {
                break;
            }
            default: {
                break;
            }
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
