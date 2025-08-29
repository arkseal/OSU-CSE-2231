import components.program.Program;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.statement.Statement;

/**
 * Put a short phrase describing the program here.
 *
 * @author Put your name here
 *
 */
public abstract class Homework24 implements Statement {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Homework24() {
    }

    /**
     * Pretty prints {@code this} to the given stream {@code out} {@code offset}
     * spaces from the left margin using
     * {@link components.program.Program#INDENT_SIZE Program.INDENT_SIZE} spaces
     * for each indentation level.
     *
     * @param out
     *            the output stream
     * @param offset
     *            the number of spaces to be placed before every nonempty line
     *            of output; nonempty lines of output that are indented further
     *            will, of course, continue with even more spaces
     * @updates out.content
     * @requires out.is_open and 0 <= offset
     * @ensures <pre>
     * out.content =
     *   #out.content * [this pretty printed offset spaces from the left margin
     *                   using Program.INDENT_SIZE spaces for indentation]
     * </pre>
     */
    @Override
    public void prettyPrint(SimpleWriter out, int offset) {
        switch (this.kind()) {
            case BLOCK: {

                int length = this.lengthOfBlock();
                for (int i = 0; i < length; i++) {
                    Statement tree = this.removeFromBlock(i);
                    tree.prettyPrint(out, offset);
                    this.addToBlock(i, tree);
                }
                break;
            }
            case IF: {

                Statement tree = this.newInstance();
                Condition condition = this.disassembleIf(tree);
                printSpaces(out, offset);

                out.println("IF " + toStringCondition(condition));
                tree.prettyPrint(out, offset + Program.INDENT_SIZE);

                for (int i = 0; i < offset; i++) {
                    out.print(" ");
                }
                out.println("END IF");
                this.assembleIf(condition, tree);
                break;
            }
            case IF_ELSE: {

                Statement tree1 = this.newInstance();
                Statement tree2 = this.newInstance();
                Condition condition = this.disassembleIfElse(tree1, tree2);
                printSpaces(out, offset);
                out.println("IF " + toStringCondition(condition) + " THEN");
                tree1.prettyPrint(out, offset + Program.INDENT_SIZE);

                printSpaces(out, offset);
                out.println("ELSE");
                tree2.prettyPrint(out, offset + Program.INDENT_SIZE);

                printSpaces(out, offset);
                out.println("END IF");
                this.assembleIfElse(condition, tree1, tree2);
                break;
            }
            case WHILE: {

                Statement tree = this.newInstance();
                Condition condition = this.disassembleWhile(tree);
                printSpaces(out, offset);
                out.println("WHILE " + toStringCondition(condition) + " DO");
                tree.prettyPrint(out, offset + Program.INDENT_SIZE);

                printSpaces(out, offset);
                out.println("END WHILE");
                this.assembleWhile(condition, tree);
                break;
            }
            case CALL: {

                String call = this.disassembleCall();
                printSpaces(out, offset);
                out.println(call);
                this.assembleCall(call);
                break;
            }
            default: {
                // this will never happen...
                break;
            }
        }
    }

    /**
     * Prints the given number of spaces to the given output stream.
     *
     * @param out
     *            the output stream
     * @param numSpaces
     *            the number of spaces to print
     * @updates out.content
     * @requires out.is_open and spaces >= 0
     * @ensures out.content = #out.content * [numSpaces spaces]
     */
    private static void printSpaces(SimpleWriter out, int numSpaces) {

    }

    /**
     * Converts c into the corresponding BL condition.
     *
     * @param c
     *            the Condition to convert
     * @return the BL condition corresponding to c
     * @ensures toStringCondition = [BL condition corresponding to c]
     */
    private static String toStringCondition(Condition c) {
        return "";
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
