import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Generates an HTML tag cloud using a user input file. Uses standard Java
 * components.
 *
 * @author Xiansheng Dou and Haresh Murugesan
 */
public final class TagCloudGenerator {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private TagCloudGenerator() {
    }

    /**
     * Sorts Integer values of Map Pairs in decreasing order.
     */
    private static final class IntegerSort
            implements Serializable, Comparator<Map.Entry<String, Integer>> {
        private static final long serialVersionUID = 1L;

        @Override
        public int compare(Map.Entry<String, Integer> i1, Map.Entry<String, Integer> i2) {
            // Compare by value in descending order (higher frequency first)
            int a = i2.getValue().compareTo(i1.getValue());
            // If values are equal, break tie by comparing keys alphabetically
            if (a == 0) {
                return i2.getKey().compareToIgnoreCase(i1.getKey());
            }
            return a;
        }
    }

    /**
     * Sorts String keys of Map Pairs in alphabetical order.
     */
    private static final class StringSort
            implements Serializable, Comparator<Map.Entry<String, Integer>> {
        private static final long serialVersionUID = 1L;

        @Override
        public int compare(Map.Entry<String, Integer> s1, Map.Entry<String, Integer> s2) {
            // Compare by key alphabetically (case-insensitive)
            int a = s1.getKey().compareToIgnoreCase(s2.getKey());
            // If keys are equal, break tie by comparing values
            if (a == 0) {
                return s1.getValue().compareTo(s2.getValue());
            }
            return a;
        }
    }

    /**
     * String for the list of possible separators (except for ").
     */
    private static final String SEPARATORS = ". ,:;'{][}|/><?!`~1234567890"
            + "@#$%^&*()-_=+";

    /**
     * Generates the set of character separators from {@code String} (the
     * separators) into {@code Set}, along with an additional separator (").
     *
     * @param str
     *            the given {@code String}
     * @return set of characters consisting of chars in str + "
     */
    private static Set<Character> generateSetofSeparators(String str) {
        // Add each character in the string to the set
        Set<Character> separators = new HashSet<>();
        for (int i = 0; i < str.length(); i++) {
            separators.add(str.charAt(i));
        }
        // Add double quote explicitly
        separators.add('"');
        return separators;
    }

    /**
     * Returns the first "word" (maximal length string of characters not in
     * {@code separators}) or "separator string" (maximal length string of
     * characters in {@code separators}) in the given {@code text} starting at
     * the given {@code position}.
     *
     * @param text
     *            the {@code String} from which to get the word or separator
     *            string
     * @param position
     *            the starting index
     * @param separators
     *            the {@code Set} of separator characters
     * @return the first word or separator string found in {@code text} starting
     *         at index {@code position}
     * @requires <pre>
     * {@code 0 <= position < |text|}
     * </pre>
     * @ensures <pre>
     * {@code nextWordOrSeparator =
     *   text[position, position + |nextWordOrSeparator|)  and
     * if entries(text[position, position + 1)) intersection separators = {}
     * then
     *   entries(nextWordOrSeparator) intersection separators = {}  and
     *   (position + |nextWordOrSeparator| = |text|  or
     *    entries(text[position, position + |nextWordOrSeparator| + 1))
     *      intersection separators /= {})
     * else
     *   entries(nextWordOrSeparator) is subset of separators  and
     *   (position + |nextWordOrSeparator| = |text|  or
     *    entries(text[position, position + |nextWordOrSeparator| + 1))
     *      is not subset of separators)}
     * </pre>
     */
    private static String nextWordOrSeparator(String text, int position,
            Set<Character> separators) {
        boolean isSeparator = separators.contains(text.charAt(position));
        int finalPosition = position + 1;
        while (finalPosition < text.length()
                && separators.contains(text.charAt(finalPosition)) == isSeparator) {
            finalPosition++;
        }
        return text.substring(position, finalPosition);
    }

    /**
     * Scans through the input file and adds words and their counts to a map.
     * Words are based off of given separators.
     *
     * @param countMap
     *            map that holds words and counts
     * @param input
     *            input file to be counted
     * @param separators
     *            set of characters that can separate words
     * @replaces countMap
     * @requires input is open
     * @ensures <pre>every key in the map is a word from input and each key
     *               has a value for how many times it appears in input
     *          </pre>
     */
    private static void fillMap(Map<String, Integer> countMap, Set<Character> separators,
            BufferedReader input) throws IOException {
        // Clear the map before use
        countMap.clear();
        // Read lines from input
        String line = input.readLine();
        while (line != null) {
            line = line.toLowerCase();
            int position = 0;
            while (position < line.length()) {
                String word = nextWordOrSeparator(line, position, separators);
                // Count only valid words (non-separators)
                if (!separators.contains(word.charAt(0))) {
                    int newCount = countMap.getOrDefault(word, 0) + 1;
                    countMap.put(word, newCount);
                }
                position += word.length();
            }
            line = input.readLine();
        }
    }

    /**
     * Using an input range of font sizes, gives a word a font corresponding to
     * its count.
     *
     * @param maxCount
     *            maximum word count
     * @param minCount
     *            minimum word count
     * @param count
     *            count of the word that needs a font size
     * @requires maxCount =< count =< minCount, maxCount > 0, and minCount > 0
     * @ensures wordFontSize is a font size (given by CSS file) that varies
     *          based on its count relative to the scale/range
     * @return correct font size for word that appears "count" number of times
     */
    private static String wordFontSize(int maxCount, int minCount, int count) {
        // Define font size range in pixels (used by CSS classes)
        final int maxFont = 48;
        final int minFont = 11;

        // Default font size range to be scaled across word counts
        int fontSize = maxFont - minFont;

        if (maxCount > minCount) {
            // Linearly interpolate count within the font size range
            fontSize *= (count - minCount);
            fontSize /= (maxCount - minCount);
            fontSize += minFont;
        } else {
            // If all counts are equal, use maximum font size
            fontSize = maxFont;
        }

        // Return corresponding CSS class name
        return "f" + fontSize;
    }

    /**
     * Fills an ArrayList full of the entries from countMap sorted by count.
     *
     * @clears countMap
     * @param countMap
     *            map of words and counts
     * @return a list of map pairs sorted numerically by count
     * @ensures countSorted (list) has all of the map pairs from the map
     */
    private static List<Map.Entry<String, Integer>> sort1(Map<String, Integer> countMap) {
        // Create a list to hold the entries from the map
        List<Map.Entry<String, Integer>> countSorted = new ArrayList<>();

        // Transfer entries from map to list using iterator, clearing map
        Iterator<Map.Entry<String, Integer>> it = countMap.entrySet().iterator();
        while (it.hasNext()) {
            countSorted.add(it.next());
            it.remove(); // remove from original map
        }

        // Sort the list in descending order based on word count
        countSorted.sort(new IntegerSort());

        // Return the sorted list
        return countSorted;
    }

    /**
     * Outputs HTML text for n words from countMap. Words printer will be those
     * that appear the most times and will be sorted alphabetically.
     *
     * @param output
     *            HTML file to print n words to
     * @param n
     *            number of highest-count words
     * @param countMap
     *            map of words and counts
     * @clears countMap
     * @ensures output content = #output content * n words from countMap
     */
    private static void sort2(PrintWriter output, int n, Map<String, Integer> countMap) {
        // Get entries sorted by frequency in descending order
        List<Map.Entry<String, Integer>> countOrder = sort1(countMap);

        // Extract top n entries
        List<Map.Entry<String, Integer>> top = new ArrayList<>();
        while (!countOrder.isEmpty() && top.size() < n) {
            top.add(countOrder.remove(0));
        }

        // Determine the highest and lowest frequency in the top entries
        int highestCount;
        int lowestCount;
        if (top.isEmpty()) {
            highestCount = 1;
            lowestCount = 1;
        } else {
            highestCount = top.get(0).getValue();
            lowestCount = top.get(top.size() - 1).getValue();
        }

        // Sort top entries alphabetically for display
        top.sort(new StringSort());

        // Output each word in a <span> with appropriate font size
        for (Map.Entry<String, Integer> wordAndCount : top) {
            String fontSize = wordFontSize(highestCount, lowestCount,
                    wordAndCount.getValue());
            String tag = "<span style=\"cursor:default\" class=\"" + fontSize
                    + "\" title=\"count: " + wordAndCount.getValue() + "\">"
                    + wordAndCount.getKey() + "</span>";
            output.println(tag);
        }
    }

    /**
     * Outputs opening tags for the HTML file.
     *
     * @param output
     *            output stream
     * @param inputFile
     *            name of the input file to read from
     * @param n
     *            number of words with highest counts
     * @updates {@code output}
     * @requires {@code output is open and inputFile is not null}
     * @ensures {@code output content = #output content * tags}
     */
    private static void outputHeader(PrintWriter output, String inputFile, int n) {
        // Print standard HTML and header section
        output.println(
                "<html><head><title>Top " + n + " words in " + inputFile + "</title>");
        output.println(
                "<link href=\"doc/tagcloud.css\" rel=\"stylesheet\" type=\"text/css\">");
        output.println("</head><body><h2>Top " + n + " words in " + inputFile + "</h2>");
        output.println("<hr>");
        output.println("<div class = \"cdiv\">");
        output.println("<p class = \"cbox\">");
    }

    /**
     * Coordinates reading input and writing tag cloud HTML.
     *
     * @param output
     *            HTML output stream
     * @param input
     *            text input stream
     * @param n
     *            number of top frequent words to output
     */
    private static void outputTagCloud(PrintWriter output, BufferedReader input, int n) {
        // Initialize word count map
        Map<String, Integer> countMap = new HashMap<>();

        // Fill map with word frequencies from input file
        try {
            fillMap(countMap, generateSetofSeparators(SEPARATORS), input);
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }

        // Generate and output tag cloud HTML
        sort2(output, n, countMap);
    }

    /**
     * Outputs closing tags for the HTML file.
     *
     * @param output
     *            output stream
     * @updates {@code output}
     * @requires {@code output is open}
     * @ensures {@code output content = #output content * [the closing tags]}
     */
    private static void outputFooter(PrintWriter output) {
        // Close the HTML structure
        output.println("</p></div></body></html>");
    }

    /**
     * Main method.
     *
     * @param args
     *            command-line arguments
     */
    public static void main(String[] args) {
        // Create a reader to accept user input from the console
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        // Prompt user for the input file name and try to open it
        String file = "";
        System.out.println("Enter the input file name: ");
        BufferedReader input = null;
        while (input == null) {
            try {
                file = in.readLine();
                input = new BufferedReader(new FileReader(file));
            } catch (IOException e) {
                System.out.println("Invalid file due to " + e);
            }
        }

        String inputFile = file;

        // Prompt user for the output file name and open it
        String outputFile = "";
        System.out.print("Enter the output file name: ");
        PrintWriter out = null;
        while (out == null) {
            try {
                outputFile = in.readLine();
                out = new PrintWriter(new BufferedWriter(new FileWriter(outputFile)));
            } catch (IOException e) {
                System.out.println("Invalid file due to " + e);
            }
        }

        // Prompt user for the number of words in the tag cloud
        int n = 0;
        System.out.print("Enter the number of words to be in the tag cloud: ");
        try {
            n = Integer.parseInt(in.readLine());
        } catch (NumberFormatException e) {
            System.err.println("Error. Number is wrong format.");
        } catch (IOException e) {
            System.err.println("Error reading input.");
        }

        // Sanitize: ensure non-negative word count
        if (n < 0) {
            n = 0;
        }

        // Generate and output the tag cloud
        outputHeader(out, inputFile, n);
        outputTagCloud(out, input, n);
        outputFooter(out);

        // Close writers and readers
        out.close();
        try {
            in.close();
        } catch (IOException e) {
            System.err.println("Error closing file.");
        }
    }
}
