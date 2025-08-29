import java.util.Comparator;

import components.map.Map;
import components.map.Map.Pair;
import components.map.Map1L;
import components.queue.Queue;
import components.queue.Queue1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Put a short phrase describing the program here.
 *
 * @author Aarush Katta
 *
 */
public final class WordCounter {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private WordCounter() {
    }

    /**
     * Compare strings in order, regardless of case.
     */
    private static final class StringComparator implements Comparator<String> {
        @Override
        public int compare(String o1, String o2) {
            return o1.toLowerCase().compareTo(o2.toLowerCase());
        }
    }

    /**
     * Ask the user for an input file and generate a HTML output file that
     * consists of the count of every word in a sorted table.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        // Create SimpleReader and SimpleWriter
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        // Create map for words and counts
        Map<String, Integer> map = new Map1L<String, Integer>();

        // Get user input for filename
        out.print("Enter a filename to read: ");
        String fname = in.nextLine();

        // Make SimpleReader
        SimpleReader fin = new SimpleReader1L(fname);

        while (!fin.atEOS()) {
            // Get next line
            String line = fin.nextLine();

            // Get every word
            for (String word : line.split("[ ,-.]")) {
                // Check if the word isn't blank
                if (!word.isBlank()) {
                    // Increment count or add word to map
                    if (map.hasKey(word)) {
                        map.replaceValue(word, map.value(word) + 1);
                    } else {
                        map.add(word, 1);
                    }
                }
            }
        }
        // Close file
        fin.close();

        // Get all the keys
        Queue<String> sorted = new Queue1L<String>();
        for (Pair<String, Integer> pair : map) {
            sorted.enqueue(pair.key());
        }
        // Sort the keys
        sorted.sort(new StringComparator());

        // Make SimpleWriter for output html
        SimpleWriter fout = new SimpleWriter1L("output.html");

        // Write header
        fout.println(String
                .format("<html><head><title>Words Counted in %s</title></head>", fname));

        // Write heading and start table
        fout.println(String.format(
                "<body><h2>Words Counted in %s</h2><hr><table border=\"1\">", fname));

        // Write table header
        fout.println("<tr><th>Word</th><th>Count</th></tr>");

        // Write table elements
        while (sorted.length() > 0) {
            String word = sorted.dequeue();
            fout.println(String.format("<tr><td>%s</td><td>%d</td></tr>", word,
                    map.value(word)));
        }

        // Close table
        fout.println("</table></body></html>");

        // Close html file
        fout.close();

        // Close input and output streams
        in.close();
        out.close();
    }

}
