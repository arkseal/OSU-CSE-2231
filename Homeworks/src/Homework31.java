import components.map.Map;
import components.program.Program.Instruction;
import components.sequence.Sequence;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.statement.Statement;
import components.statement.StatementKernel.Condition;

/**
 * Put a short phrase describing the program here.
 *
 * @author Aarush Katta
 *
 */
public final class Homework31 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Homework31() {
    }

    /**
     * Generates the sequence of virtual machine instructions ("byte codes")
     * corresponding to {@code s} and appends it at the end of {@code cp}.
     *
     * @param s
     *            the {@code Statement} for which to generate code
     * @param context
     *            the {@code Context} in which to find user defined instructions
     * @param cp
     *            the {@code Sequence} containing the generated code
     * @updates cp
     * @ensures <pre>
     * if [all instructions called in s are either primitive or
     *     defined in context]  and
     *    [context does not include any calling cycles, i.e., recursion] then
     *  cp = #cp * [sequence of virtual machine "byte codes" corresponding to s]
     * else
     *  [reports an appropriate error message to the console and terminates client]
     * </pre>
     */
    private static void generateCodeForStatement(Statement s,
            Map<String, Statement> context, Sequence<Integer> cp) {

        final int dummy = 0;

        switch (s.kind()) {
            case BLOCK: {
                for (int i = 0; i < s.lengthOfBlock(); i++) {
                    Statement b = s.removeFromBlock(i);
                    generateCodeForStatement(b, context, cp);
                    s.addToBlock(i, b);
                }
                break;
            }
            case IF: {
                Statement b = s.newInstance();
                Condition c = s.disassembleIf(b);

                // adds JUMP_IF_....
                cp.add(cp.length(), conditionalJump(c).byteCode());

                // jump to line location
                int jump = cp.length();
                cp.add(cp.length(), dummy);

                generateCodeForStatement(b, context, cp);

                // new length will be jump to location
                cp.replaceEntry(jump, cp.length());
                s.assembleIf(c, b);
                break;
            }
            case IF_ELSE: {
                Statement b1 = s.newInstance();
                Statement b2 = s.newInstance();
                Condition c = s.disassembleIfElse(b1, b2);

                // adds JUMP_IF_....
                cp.add(cp.length(), conditionalJump(c).byteCode());

                // jump to line location
                int jump1 = cp.length();
                cp.add(cp.length(), dummy);

                generateCodeForStatement(b1, context, cp);

                // Now add else jump
                cp.add(cp.length(), Instruction.JUMP.byteCode());
                int jump2 = cp.length();
                cp.add(cp.length(), dummy);

                // new length will be jump to location
                cp.replaceEntry(jump1, cp.length());

                generateCodeForStatement(b2, context, cp);

                cp.replaceEntry(jump2, cp.length());

                s.assembleIfElse(c, b1, b2);
                break;
            }
            case WHILE: {
                Statement b = s.newInstance();
                Condition c = s.disassembleWhile(b);

                int cond = cp.length();
                cp.add(cp.length(), conditionalJump(c).byteCode());

                int jump = cp.length();
                cp.add(cp.length(), dummy);

                generateCodeForStatement(b, context, cp);

                cp.add(cp.length(), Instruction.JUMP.byteCode());
                cp.add(cp.length(), cond);

                cp.replaceEntry(jump, cp.length());

                s.assembleWhile(c, b);
                break;
            }
            case CALL: {
                String label = s.disassembleCall();
                if (context.hasKey(label)) {
                    generateCodeForStatement(context.value(label), context, cp);
                } else {
                    cp.add(cp.length(),
                            Instruction.valueOf(label.toUpperCase()).byteCode());
                }
                s.assembleCall(label);
                break;
            }
            default:
                break;
        }
    }

    /**
     * Converts {@code Condition} into corresponding conditional jump
     * instruction byte code.
     *
     * @param c
     *            the {@code Condition} to be converted
     * @return the conditional jump instruction byte code corresponding to
     *         {@code c}
     * @ensures <pre>
     * conditionalJump =
     *  [conditional jump instruction byte code corresponding to c]
     * </pre>
     */
    private static Instruction conditionalJump(Condition c) {
        return null;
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
