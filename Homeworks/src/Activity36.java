import components.map.Map;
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
public final class Activity36 {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private Activity36() {
    }

    /**
     * Makes code work.
     *
     * @param statement
     * @param oldName
     * @param newName
     */
    private static void renameInstruction(Statement statement, String oldName,
            String newName) {

    }

    /**
     * Activity Code.
     *
     * @param p
     * @param oldName
     * @param newName
     */
    private static void renameInstruction(Program p, String oldName, String newName) {
        Map<String, Statement> context = p.newContext();
        p.swapContext(context);

        Map<String, Statement> newContext = p.newContext();

        for (Map.Pair<String, Statement> pair : context) {
            String name = pair.key();
            Statement statement = pair.value();
            if (name.equals(oldName)) {
                name = newName;
            }
            renameInstruction(statement, oldName, newName);
            newContext.add(name, statement);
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
