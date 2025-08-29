import java.util.Comparator;

import components.map.Map;
import components.map.Map.Pair;
import components.map.Map1L;
import components.set.Set;
import components.set.Set1L;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.sortingmachine.SortingMachine;
import components.sortingmachine.SortingMachine1L;
import components.utilities.Reporter;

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
     * Sorts integer values of Map.Pair in greater than order.
     */
    private static final class IntegerSort
            implements Comparator<Map.Pair<String, Integer>> {
        @Override
        public int compare(Map.Pair<String, Integer> o1, Map.Pair<String, Integer> o2) {
            return o2.value().compareTo(o1.value());
        }
    }

    /**
     * Sorts string keys of Map.Pair in alphabetical order regardless of case.
     */
    private static final class StringSort
            implements Comparator<Map.Pair<String, Integer>> {
        @Override
        public int compare(Map.Pair<String, Integer> o1, Map.Pair<String, Integer> o2) {
            return o1.key().toLowerCase().compareTo(o2.key().toLowerCase());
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
     **/
    private static Set<Character> generateSeparatorSet() {
        // Make set
        Set<Character> separators = new Set1L<Character>();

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

        int end = position;
        boolean ifSep = set.contains(text.charAt(position));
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
     * @requires in.is_open
     * @ensures <pre> in.is_open and in.content = <> and generateWordMap =
     * word and word count for every word in #in.content
     * </pre>
     */
    private static Map<String, Integer> generateWordMap(SimpleReader in) {
        assert in != null : "Violation of: in is not null";
        assert in.isOpen() : "Violation of: in.is_open";

        // Create separators
        Set<Character> separators = generateSeparatorSet();

        // Create map
        Map<String, Integer> map = new Map1L<String, Integer>();

        // Loop through all input
        while (!in.atEOS()) {
            String text = in.nextLine();
            int pos = 0;
            while (pos < text.length()) {
                // Get next word or separator string
                String wordOrSep = nextWordOrSeparator(text, pos, separators);

                // If not separator, check if word is in map
                // If so add one to the value, else add word to map with value=1
                if (!separators.contains(wordOrSep.charAt(0))) {
                    wordOrSep = wordOrSep.toLowerCase();

                    if (map.hasKey(wordOrSep)) {
                        map.replaceValue(wordOrSep, map.value(wordOrSep) + 1);
                    } else {
                        map.add(wordOrSep, 1);
                    }
                }

                // Increment position
                pos += wordOrSep.length();
            }
        }
        return map;
    }

    /**
     * Sorts the {@code map} by word count and keeps the first {@code n} words,
     * returning an array with the first element being the maximum word count,
     * and the second element being the minimum word count.
     *
     * @param map
     *            map of words and word count
     * @param n
     *            number of words to be kept in the tag cloud
     * @return integer array of length 2 with the elements being the maximum and
     *         minimum word count in the trimmed map
     * @replaces map
     * @requires map /= {} and 0 < n < |map|
     * @ensures <pre>
     * trimMapAndReturnMaxMin = [max word count, min word count]
     * </pre>
     */
    private static int[] trimMapAndReturnMaxMin(Map<String, Integer> map, int n) {
        assert map != null : "Violation of: map is not null";
        assert map.size() != 0 : "Violation of: map is not empty";
        assert n > 0 : "Violation of: n > 0";
        assert n < map.size() : "Violation of: n < |map|";

        // Create SortingMachine for sorted map
        Comparator<Pair<String, Integer>> order = new IntegerSort();
        SortingMachine<Pair<String, Integer>> sortedMap = new SortingMachine1L<>(order);

        // Add to SortingMachine
        while (map.size() > 0) {
            sortedMap.add(map.removeAny());
        }
        sortedMap.changeToExtractionMode();

        // Add first pair manually to get max
        Pair<String, Integer> p = sortedMap.removeFirst();
        map.add(p.key(), p.value());

        // Store max count
        int max = p.value();

        // Add the first n pairs in SortingMachine to map
        for (int i = 0; i < n - 2; i++) {
            p = sortedMap.removeFirst();
            map.add(p.key(), p.value());
        }

        // In case if n == 1, set the min to max and don't add another word to the map
        int min = max;
        if (n != 1) {
            p = sortedMap.removeFirst();
            map.add(p.key(), p.value());
            min = p.value();
        }

        return new int[] { max, min };
    }

    /**
     * Generates HTML code from {@code map} and writes to {@code out}.
     *
     * @param map
     *            map of words and word count
     * @param max
     *            maximum word count in the map
     * @param min
     *            minimum word count in the map
     * @param inputFilename
     *            file name of the program
     * @param n
     *            number of words to be kept in the tag cloud
     * @param out
     *            out stream
     * @requires out.is_open and map /= {} and 0 < min <= max
     * @ensures <pre>
     * out.is_open and out.content = #out.content * [HTML code for tag cloud]
     * </pre>
     */
    private static void outputHTML(Map<String, Integer> map, int max, int min,
            String inputFilename, int n, SimpleWriter out) {
        assert out != null : "Violation of: out is not null";
        assert out.isOpen() : "Violation of: out.is_open";
        assert map != null : "Violation of: map is not null";
        assert map.size() != 0 : "Violation of: map is not empty";
        assert 0 < min : "Violation of: 0 < map";
        assert min <= max : "Violation of: min <= map";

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

        // Write word content from map
        // Make SortingMachine
        Comparator<Pair<String, Integer>> order = new StringSort();
        SortingMachine<Pair<String, Integer>> sortedMap = new SortingMachine1L<>(order);

        // Add pairs to SortingMachine and sort them
        for (Pair<String, Integer> p : map) {
            sortedMap.add(p);
        }
        sortedMap.changeToExtractionMode();

        // Write span tag for each word with corresponding
        while (sortedMap.size() > 0) {
            Pair<String, Integer> p = sortedMap.removeFirst();
            String word = p.key();
            int count = p.value();

            // Calculate the font size
            int fontSize = (int) (((double) (count - min)) / (max - min)
                    * (maxFont - minFont)) + minFont;
            System.out.println("" + max + " " + min);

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
        // Create SimpleReader and SimpleWriter
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        // Get user input
        out.print("Enter a filename to read: ");
        String fname = in.nextLine();

        out.print("Enter a filename to output to: ");
        String outname = in.nextLine();

        out.print("Enter a positive integer N for the number of words"
                + "to be included in the generated tag cloud: ");
        int n = in.nextInteger();

        Reporter.assertElseFatalError(n > 0,
                "Invalid value for n: number of words must be positive (n > 0).");

        // Make SimpleReader
        SimpleReader fin = new SimpleReader1L(fname);

        // Make SimpleWriter
        SimpleWriter fout = new SimpleWriter1L(outname);

        // Generate map
        Map<String, Integer> map = generateWordMap(fin);

        // Trim map and get max and min word count
        int[] maxMin = trimMapAndReturnMaxMin(map, n);
        int max = maxMin[0];
        int min = maxMin[1];

        // Output to HTML
        outputHTML(map, max, min, fname, n, fout);

        // Close HTML file
        fout.close();

        // Close input and output streams
        in.close();
        out.close();
    }
}
