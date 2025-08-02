import components.map.Map;
import components.program.Program;
import components.program.Program1;
import components.queue.Queue;
import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.statement.Statement;
import components.utilities.Reporter;
import components.utilities.Tokenizer;

/**
 * Layered implementation of secondary method {@code parse} for {@code Program}.
 *
 * @author Xiansheng Dou and Haresh Murugesan
 *
 */
public final class Program1Parse1 extends Program1 {

    /*
     * Private members --------------------------------------------------------
     */

    /**
     * Parses a single BL instruction from {@code tokens} returning the
     * instruction name as the value of the function and the body of the
     * instruction in {@code body}.
     *
     * @param tokens
     *            the input tokens
     * @param body
     *            the instruction body
     * @return the instruction name
     * @replaces body
     * @updates tokens
     * @requires <pre>
     * [<"INSTRUCTION"> is a prefix of tokens]  and
     *  [<Tokenizer.END_OF_INPUT> is a suffix of tokens]
     * </pre>
     * @ensures <pre>
     * if [an instruction string is a proper prefix of #tokens]  and
     *    [the beginning name of this instruction equals its ending name]  and
     *    [the name of this instruction does not equal the name of a primitive
     *     instruction in the BL language] then
     *  parseInstruction = [name of instruction at start of #tokens]  and
     *  body = [Statement corresponding to the block string that is the body of
     *          the instruction string at start of #tokens]  and
     *  #tokens = [instruction string at start of #tokens] * tokens
     * else
     *  [report an appropriate error message to the console and terminate client]
     * </pre>
     */
    private static String parseInstruction(Queue<String> tokens, Statement body) {
        assert tokens != null : "Violation of: tokens is not null";
        assert body != null : "Violation of: body is not null";
        assert tokens.length() > 0 && tokens.front().equals("INSTRUCTION")
                : "Violation of: <\"INSTRUCTION\"> is proper prefix of tokens";

        // Dequeue the first 3 tokens and make sure that they are correct
        // tokens and identifier
        Reporter.assertElseFatalError(tokens.dequeue().equals("INSTRUCTION"),
                "Invalid token: Expected 'INSTRUCTION' but got " + tokens.front());

        String startName = tokens.dequeue();
        Reporter.assertElseFatalError(Tokenizer.isIdentifier(startName),
                "Invalid identifier: " + startName + " is not a valid identifier.");

        Reporter.assertElseFatalError(tokens.dequeue().equals("IS"),
                "Invalid token: Expected 'IS' but got " + tokens.front());

        // Parse the block (instruction body)
        body.parseBlock(tokens);

        // Dequeue the last 2 tokens and ensure correct token and identifier
        Reporter.assertElseFatalError(tokens.dequeue().equals("END"),
                "Invalid token: Expected 'END' but got " + tokens.front());

        String endName = tokens.dequeue();
        Reporter.assertElseFatalError(Tokenizer.isIdentifier(endName),
                "Invalid identifier: " + endName + " is not a valid identifier.");

        Reporter.assertElseFatalError(startName.equals(endName),
                "Error: Instruction name mismatch. Start name: " + startName
                        + ", End name: " + endName);

        return endName;
    }

    /*
     * Constructors -----------------------------------------------------------
     */

    /**
     * No-argument constructor.
     */
    public Program1Parse1() {
        super();
    }

    /*
     * Public methods ---------------------------------------------------------
     */

    @Override
    public void parse(SimpleReader in) {
        assert in != null : "Violation of: in is not null";
        assert in.isOpen() : "Violation of: in.is_open";
        Queue<String> tokens = Tokenizer.tokens(in);
        this.parse(tokens);
    }

    @Override
    public void parse(Queue<String> tokens) {
        // Ensure tokens is not null and contains at least one element
        assert tokens != null : "Violation of: tokens is not null";
        assert tokens.length() > 0
                : "Violation of: Tokenizer.END_OF_INPUT is a suffix of tokens";

        /*
         * Parse the start of the program Ensure the first token is "PROGRAM",
         * then parse the program name and the "IS" token.
         */
        Reporter.assertElseFatalError(tokens.dequeue().equals("PROGRAM"),
                "Invalid token: Expected 'PROGRAM' but got " + tokens.front());
        String startName = tokens.dequeue();
        Reporter.assertElseFatalError(Tokenizer.isIdentifier(startName),
                "Invalid identifier: " + startName + " is not a valid identifier.");
        Reporter.assertElseFatalError(tokens.dequeue().equals("IS"),
                "Invalid token: Expected 'IS' but got " + tokens.front());

        /*
         * Parse the instructions in the program Continue parsing instructions
         * until encountering "BEGIN".
         */
        Map<String, Statement> ctxt = this.newContext();
        while (!tokens.front().equals("BEGIN")) {
            // Parse the body of the instruction
            Statement body = this.newBody();
            String instr = parseInstruction(tokens, body);

            // Ensure the instruction name is not a keyword and is unique
            Reporter.assertElseFatalError(!Tokenizer.isKeyword(instr),
                    "Identifier cannot be a keyword of the language.");
            Reporter.assertElseFatalError(!ctxt.hasKey(instr),
                    "Duplicate identifier used as instruction name.");

            // Add the instruction name and body to the context
            ctxt.add(instr, body);
        }

        /*
         * Parse the main block of the program Ensure the "BEGIN" token is
         * present and parse the statement block.
         */
        Reporter.assertElseFatalError(tokens.dequeue().equals("BEGIN"),
                "Invalid token: Expected 'BEGIN' but got " + tokens.front());
        Statement block = this.newBody();
        block.parseBlock(tokens);

        /*
         * Parse the end of the program Ensure the "END" token is present, parse
         * the end identifier and check if the program start and end names
         * match.
         */
        Reporter.assertElseFatalError(tokens.dequeue().equals("END"),
                "Invalid token: Expected 'END' but got " + tokens.front());
        String endName = tokens.dequeue();
        Reporter.assertElseFatalError(Tokenizer.isIdentifier(endName),
                "Invalid identifier: " + endName + " is not a valid identifier.");
        Reporter.assertElseFatalError(startName.equals(endName),
                "Error: Instruction name mismatch. Start name: " + startName
                        + ", End name: " + endName);

        /*
         * Ensure the program terminates correctly Check that the program ends
         * with Tokenizer.END_OF_INPUT.
         */
        String endOfInput = tokens.dequeue();
        Reporter.assertElseFatalError(endOfInput.equals(Tokenizer.END_OF_INPUT),
                "Program does not terminate properly.");

        /*
         * Update the current program's name, context, and body
         */
        this.setName(startName);
        this.swapContext(ctxt);
        this.swapBody(block);
    }

    /*
     * Main test method -------------------------------------------------------
     */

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
         * Get input file name
         */
        out.print("Enter valid BL program file name: ");
        String fileName = in.nextLine();
        /*
         * Parse input file
         */
        out.println("*** Parsing input file ***");
        Program p = new Program1Parse1();
        SimpleReader file = new SimpleReader1L(fileName);
        Queue<String> tokens = Tokenizer.tokens(file);
        file.close();
        p.parse(tokens);
        /*
         * Pretty print the program
         */
        out.println("*** Pretty print of parsed program ***");
        p.prettyPrint(out);

        in.close();
        out.close();
    }

}
