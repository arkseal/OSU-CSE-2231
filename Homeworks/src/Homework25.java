import components.map.Map;
import components.program.Program;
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
public final class Homework25 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Homework25() {
    }

    /**
     * Refactors the given {@code Statement} by renaming every occurrence of
     * instruction {@code oldName} to {@code newName}. Every other statement is
     * left unmodified.
     *
     * @param s
     *            the {@code Statement}
     * @param oldName
     *            the name of the instruction to be renamed
     * @param newName
     *            the new name of the renamed instruction
     * @updates s
     * @requires [newName is a valid IDENTIFIER]
     * @ensures <pre>
     * s = [#s refactored so that every occurrence of instruction oldName
     *   is replaced by newName]
     * </pre>
     */
    public static void renameInstruction(Statement s, String oldName, String newName) {
        switch (s.kind()) {
            case BLOCK: {
                for (int i = 0; i < s.lengthOfBlock(); i++) {
                    Statement tree = s.removeFromBlock(i);
                    renameInstruction(tree, oldName, newName);
                    s.addToBlock(i, s);
                }
                break;
            }
            case IF: {
                Statement tree = s.newInstance();
                Condition c = s.disassembleIf(tree);

                renameInstruction(tree, oldName, newName);

                s.assembleIf(c, tree);
                break;
            }
            case IF_ELSE: {
                Statement tree1 = s.newInstance();
                Statement tree2 = s.newInstance();
                Condition c = s.disassembleIfElse(tree1, tree2);

                renameInstruction(tree1, oldName, newName);
                renameInstruction(tree2, oldName, newName);

                s.assembleIfElse(c, tree1, tree2);
                break;
            }
            case WHILE: {
                Statement tree = s.newInstance();
                Condition c = s.disassembleWhile(tree);

                renameInstruction(tree, oldName, newName);

                s.assembleWhile(c, tree);
                break;
            }
            case CALL: {
                String name = s.disassembleCall();
                if (name.equals(oldName)) {
                    name = newName;
                }
                s.assembleCall(name);
                break;
            }
            default:
                break;
        }
    }

    /**
     * Refactors the given {@code Program} by renaming instruction
     * {@code oldName}, and every call to it, to {@code newName}. Everything
     * else is left unmodified.
     *
     * @param p
     *            the {@code Program}
     * @param oldName
     *            the name of the instruction to be renamed
     * @param newName
     *            the new name of the renamed instruction
     * @updates p
     * @requires <pre>
     * oldName is in DOMAIN(p.context)  and
     * [newName is a valid IDENTIFIER]  and
     * newName is not in DOMAIN(p.context)
     * </pre>
     * @ensures <pre>
     * p = [#p refactored so that instruction oldName and every call
     *   to it are replaced by newName]
     * </pre>
     */
    public static void renameInstruction(Program p, String oldName, String newName) {
        Map<String, Statement> context = p.newContext();
        Map<String, Statement> newContext = p.newContext();
        p.swapContext(context);

        while (context.size() > 0) {
            Map.Pair<String, Statement> pair = context.removeAny();
            String name = pair.key();
            Statement s = pair.value();

            if (name.equals(oldName)) {
                name = newName;
            }
            renameInstruction(s, oldName, newName);
            newContext.add(name, s);
        }

        p.swapContext(newContext);

        Statement body = p.newBody();
        p.swapBody(body);

        renameInstruction(body, oldName, newName);

        p.swapBody(body);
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
