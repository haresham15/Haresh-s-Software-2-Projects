import java.util.Comparator;

import components.map.Map;
import components.map.Map1L;
import components.queue.Queue;
import components.queue.Queue1L;
import components.set.Set;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Put a short phrase describing the program here.
 *
 * @author Haresh Murugesan
 *
 */
public final class WordCounter {

    private static char[] seperators = { '\n', '\r', ' ', '-', ':', ';', '.', ',', };

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        SimpleReader in = new SimpleReader1L();

        out.println("Enter the name of a input file: ");
        String inputText = in.nextLine();
        SimpleReader input = new SimpleReader1L(inputText);

        out.println("Enter the name of a output file: ");
        String outputText = in.nextLine();
        SimpleWriter output = new SimpleWriter1L(outputText);

        Queue<String> words = new Queue1L();
        Map<String, Integer> wordCounts = new Map1L<>();
        getWords(input, wordCounts, words);
        words.sort(Comparator.naturalOrder());
        outputHeader(output, outputText);

        String word = "";
        int length = words.length();
        for (int i = 0; i < length; i++) {
            word = words.dequeue();
            int value = wordCounts.value(word);
            outputTableElements(output, word, value);
            words.enqueue(word);
        }

        output.println("</table>");
        output.println("</body>");
        output.println("</html>");

        input.close();
        output.close();
        out.close();
        in.close();
    }

    private static void generateElements(String str, Set<Character> charSet) {
        assert str != null : "Violation of: str is not null";
        assert charSet != null : "Violation of: charSet is not null";

        charSet.clear(); // Clear the set to ensure it only contains elements from the given string
        for (int i = 0; i < str.length(); i++) {
            charSet.add(str.charAt(i)); // Add each character to the set
        }
    }

    private static boolean isSep(char characters) {
        for (int i = 0; i < seperators.length; i++) {
            if (characters == seperators[i]) {
                return true;
            }
        }
        return false;
    }

    private static void getWords(SimpleReader input, Map<String, Integer> wordCount,
            Queue<String> words) {
        while (!input.atEOS()) {
            String line = input.nextLine();
            int position = 0;
            while (position < line.length()) {
                String token = nextWordOrSeparator(line, position);
                position += token.length();
                if (!isSep(token.charAt(0))) {
                    String word = token.toLowerCase();
                    if (!wordCount.hasKey(word)) {
                        wordCount.add(word, 1);
                        words.enqueue(word);
                    } else {
                        int count = wordCount.value(word);
                        wordCount.replaceValue(word, count + 1);
                    }
                }
            }
        }
    }

    private static void outputTableElements(SimpleWriter output, String word, int val) {
        output.println("<tr><td>" + word + "</td><td>" + val + "</td></tr>");
    }

    private static void outputHeader(SimpleWriter fileOutput, String inputFileText) {
        fileOutput.println("<html>");
        fileOutput.println("<head><title> Word Count </title></head>");
        fileOutput.println("<body>");
        fileOutput.println("<h1> Results </h1>");
        fileOutput.println("<h2> Input: " + inputFileText + "</h2>");
        fileOutput.println("<table border = \"1\">");
        fileOutput.println("<tr><th> Word </th><th> Counts </th></tr>");
    }

    private static String nextWordOrSeparator(String text, int position) {
        StringBuilder result = new StringBuilder();
        boolean isSeparator = isSep(text.charAt(position));
        while (position < text.length() && isSep(text.charAt(position)) == isSeparator) {
            result.append(text.charAt(position));
            position++;
        }
        return result.toString();
        //checking if the next word in order is a seperator or word
    }
}
