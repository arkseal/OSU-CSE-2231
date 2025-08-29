import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * Generates an HTML tag cloud using a user input file.
 *
 * @author Aarush Katta
 * @author Aaranv Bhagwan
 *
 */
public final class TagCloudGenerator {

    /**
     * No argument constructor--private to prevent instantiation.
     */
    private TagCloudGenerator() {
    }

    /**
     * Sorts integer values of Map.Entry in greater than order.
     */
    private static final class IntegerSort
            implements Comparator<Map.Entry<String, Integer>> {
        @Override
        public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
            return o2.getValue().compareTo(o1.getValue());
        }
    }

    /**
     * Sorts string keys of Map.Entry in alphabetical order regardless of case.
     */
    private static final class StringSort
            implements Comparator<Map.Entry<String, Integer>> {
        @Override
        public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
            return o1.getKey().compareToIgnoreCase(o2.getKey());
        }
    }

    /**
     * String for the list of separators.
     */
    private static final String SEPARATORS = ",<.>/?;:'\"[{]}\\|1234567890"
            + "`~!@#$%^&*()-_=+" + " \t\r\n";

    /**
     * Generates a {@code Set} of character separators from {@code SEPARATORS}.
     *
     * @return {@code Set} of characters containing of chars in
     *         {@code SEPARATORS}
     * @ensures {@code generateSetofSeparators = chars in @code SEPARATORS}
     */
    private static Set<Character> generateSeparatorSet() {
        // Make set
        Set<Character> separators = new HashSet<Character>();

        // Add separators to set
        for (char c : SEPARATORS.toCharArray()) {
            if (!separators.contains(c)) {
                separators.add(c);
            }
        }

        return separators;
    }

    /**
     * Returns the first "word" (maximal length string of characters not in
     * {@code SEPARATORS}) or "separator string" (maximal length string of
     * characters in {@code SEPARATORS}) in the given {@code text} starting at
     * the given {@code position}.
     *
     * @param text
     *            the {@code String} from which to get the word or separator
     *            string
     * @param position
     *            the starting index
     * @param set
     *            the set of separator characters
     * @return the first word or separator string found in {@code text} starting
     *         at index {@code position}
     * @requires 0 <= position < |text|
     * @ensures <pre>
     * nextWordOrSeparator =
     *   text[position, position + |nextWordOrSeparator|)  and
     * if entries(text[position, position + 1)) intersection entries(SEPARATORS) = {}
     * then
     *   entries(nextWordOrSeparator) intersection entries(SEPARATORS) = {}  and
     *   (position + |nextWordOrSeparator| = |text|  or
     *    entries(text[position, position + |nextWordOrSeparator| + 1))
     *      intersection entries(SEPARATORS) /= {})
     * else
     *   entries(nextWordOrSeparator) is subset of entries(SEPARATORS)  and
     *   (position + |nextWordOrSeparator| = |text|  or
     *    entries(text[position, position + |nextWordOrSeparator| + 1))
     *      is not subset of entries(SEPARATORS))
     * </pre>
     */
    private static String nextWordOrSeparator(String text, int position,
            Set<Character> set) {
        assert text != null : "Violation of: text is not null.";
        assert set != null : "Violation of: set is not null.";
        assert 0 <= position : "Violation of: 0 <= position";
        assert position < text.length() : "Violation of: position < |text|";

        // Set position value
        int end = position;

        // See if we're checking for separators or characters
        boolean ifSep = set.contains(text.charAt(position));

        // Keep changing the end index until we need to stop
        while (end < text.length() && set.contains(text.charAt(end)) == ifSep) {
            end++;
        }

        return text.substring(position, end);
    }

    /**
     * Generates a {@code map} containing the words from the input file and the
     * corresponding word count, reading {@code in} until it's at EOS.
     *
     * @param in
     *            the input stream
     * @return map of words and word count of every word read from {@code in}
     * @ensures generateWordMap = word and word count for every word in
     *          {@code in}
     */
    private static Map<String, Integer> generateWordMap(BufferedReader in)
            throws IOException {
        assert in != null : "Violation of: in is not null";

        // Create separators
        Set<Character> separators = generateSeparatorSet();

        // Create map
        Map<String, Integer> map = new HashMap<String, Integer>();

        // Loop through all input
        String text = in.readLine();
        while (text != null) {
            int pos = 0;
            while (pos < text.length()) {
                // Get next word or separator string
                String wordOrSep = nextWordOrSeparator(text, pos, separators);

                // If not separator, check if word is in map
                // If so add one to the value, else add word to map with value=1
                if (!separators.contains(wordOrSep.charAt(0))) {
                    wordOrSep = wordOrSep.toLowerCase();

                    if (map.containsKey(wordOrSep)) {
                        map.replace(wordOrSep, map.get(wordOrSep) + 1);
                    } else {
                        map.put(wordOrSep, 1);
                    }
                }

                // Increment position
                pos += wordOrSep.length();
            }

            // Next line
            text = in.readLine();
        }
        return map;
    }

    /**
     * Sorts the {@code entries} by word count and keeps the first {@code n}
     * words, returning an array with the first element being the maximum word
     * count, and the second element being the minimum word count.
     *
     * @param entries
     *            list of the map entries of words and word count
     * @param n
     *            number of words to be kept in the tag cloud
     * @return integer array of length 2 with the elements being the maximum and
     *         minimum word count in the trimmed map
     * @replaces entries
     * @requires entries /= <> and 0 < n < |entries|
     * @ensures <pre>
     * trimMapAndReturnMaxMin = [max word count, min word count]
     * </pre>
     */
    private static int[] trimMapAndReturnMaxMin(List<Map.Entry<String, Integer>> entries,
            int n) {
        assert entries != null : "Violation of: entries is not null";
        assert entries.size() != 0 : "Violation of: entries is not empty";
        assert n > 0 : "Violation of: n > 0";
        assert n < entries.size() : "Violation of: n < |entries|";

        // Create Comparator and sort list of entries
        Comparator<Map.Entry<String, Integer>> order = new IntegerSort();
        entries.sort(order);

        List<Map.Entry<String, Integer>> removeList = entries.subList(n, entries.size());
        removeList.clear();

        // Store max count
        int max = entries.get(0).getValue();

        // Store min count
        int min = entries.get(n - 1).getValue();

        return new int[] { max, min };
    }

    /**
     * Generates HTML code from {@code entries} and writes to {@code out}.
     *
     * @param entries
     *            list of the map entries of words and word count
     * @param max
     *            maximum word count in entries
     * @param min
     *            minimum word count in entries
     * @param inputFilename
     *            file name of the program
     * @param n
     *            number of words to be kept in the tag cloud
     * @param out
     *            out stream
     * @requires entries /= <> and 0 < min <= max
     * @ensures [HTML code for tag cloud] is printed to out
     */
    private static void outputHTML(List<Map.Entry<String, Integer>> entries, int max,
            int min, String inputFilename, int n, PrintWriter out) {
        assert out != null : "Violation of: out is not null";
        assert entries != null : "Violation of: entries is not null";
        assert entries.size() != 0 : "Violation of: entries is not empty";
        assert 0 < min : "Violation of: 0 < min";
        assert min <= max : "Violation of: min <= max";

        final int maxFont = 48;
        final int minFont = 11;

        // Write HTML head
        out.println("<html>\n<head>");
        out.println(String.format("<title>Top %d words in %s</title>", n, inputFilename));
        out.println("<link href=\"https://cse22x1.engineering.osu.edu/2231/web-sw2"
                + "/assignments/projects/tag-cloud-generator/data/tagcloud.css\""
                + " rel=\"stylesheet\" type=\"text/css\">\n"
                + "<link href=\"tagcloud.css\" rel=\"stylesheet\" type=\"text/css\">");
        out.println("</head>");

        // Write HTML body
        out.println("<body>");
        out.println(String.format("<h2>Top %d words in %s</h2>", n, inputFilename));
        out.println("<hr>\n<div class=\"cdiv\">\n<p class=\"cbox\">");

        // Write word content from map entries
        // Sort map entries
        Comparator<Map.Entry<String, Integer>> order = new StringSort();
        entries.sort(order);

        // Write span tag for each word with corresponding
        for (Map.Entry<String, Integer> entry : entries) {
            String word = entry.getKey();
            int count = entry.getValue();

            // Calculate the font size
            int fontSize = (int) (((double) (count - min)) / (max - min)
                    * (maxFont - minFont)) + minFont;

            out.println(String.format("<span style=\"cursor:default\" class=\"f%d\" "
                    + "title=\"count: %d\">%s</span>", fontSize, count, word));
        }

        // Write closing tags
        out.println("</p>\n</div>\n</body>\n</html>");
    }

    /**
     * Ask the user for an input file and generate a HTML output file that
     * consists of the count of every word in a sorted table.
     *
     * @param args
     *            the command line arguments: not used
     */
    public static void main(String[] args) {
        // Create Scanner for user input
        Scanner in = new Scanner(System.in);

        // Get user input
        System.out.print("Enter a filename to read: ");
        String fname = in.nextLine();

        System.out.print("Enter a filename to output to: ");
        String outname = in.nextLine();

        System.out.print("Enter a positive integer N for the number of words"
                + "to be included in the generated tag cloud: ");
        int n = in.nextInt();

        // Close input stream early, in case program exits early due to IOException
        in.close();

        if (n <= 0) {
            System.err.println(
                    "Invalid value for n: number of words must be positive (n > 0).");
            return;
        }

        // Declare variables
        BufferedReader fin;
        PrintWriter fout;
        Map<String, Integer> map;

        try {
            // Get input and output files
            fin = new BufferedReader(new FileReader(fname));
            fout = new PrintWriter(new BufferedWriter(new FileWriter(outname)));

            // Generate map
            map = generateWordMap(fin);
        } catch (IOException e) {
            System.err.print("Error when handling file IO: " + e.toString());
            return;
        }

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(map.entrySet());

        // Trim map and get max and min word count
        int[] maxMin = trimMapAndReturnMaxMin(entries, n);
        int max = maxMin[0];
        int min = maxMin[1];

        // Output to HTML
        outputHTML(entries, max, min, fname, n, fout);

        // Close HTML file
        fout.close();
    }
}
