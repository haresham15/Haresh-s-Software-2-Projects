import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.naturalnumber.NaturalNumber;

/**
 * JUnit test fixture for {@code NaturalNumber}'s constructors and kernel
 * methods.
 *
 * @author Xiansheng Dou and Haresh Murugesan
 *
 */
public abstract class NaturalNumberTest {

    /**
     * Represents the value 0, used for testing zero initialization and boundary
     * cases.
     */
    private static final int ZERO = 0;

    /** Represents a small non-zero integer, used for regular test cases. */
    private static final int SMALL = 123;

    /** Represents a medium-sized non-zero integer, used for testing. */
    private static final int MEDIUM = 369;

    /**
     * Represents a large non-zero integer, used for boundary and regular test
     * cases.
     */
    private static final int LARGE = 789;

    /** Represents a numeric string, used to test the string constructor. */
    private static final String STR = "258";

    /** Represents a single-digit multiplier, used to test multiplyBy10. */
    private static final int MULTIPLIER = 4;

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @return the new number
     * @ensures constructorTest = 0
     */
    protected abstract NaturalNumber constructorTest();

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param i
     *            {@code int} to initialize from
     * @return the new number
     * @requires i >= 0
     * @ensures constructorTest = i
     */
    protected abstract NaturalNumber constructorTest(int i);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param s
     *            {@code String} to initialize from
     * @return the new number
     * @requires there exists n: NATURAL (s = TO_STRING(n))
     * @ensures s = TO_STRING(constructorTest)
     */
    protected abstract NaturalNumber constructorTest(String s);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param n
     *            {@code NaturalNumber} to initialize from
     * @return the new number
     * @ensures constructorTest = n
     */
    protected abstract NaturalNumber constructorTest(NaturalNumber n);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @return the new number
     * @ensures constructorRef = 0
     */
    protected abstract NaturalNumber constructorRef();

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param i
     *            {@code int} to initialize from
     * @return the new number
     * @requires i >= 0
     * @ensures constructorRef = i
     */
    protected abstract NaturalNumber constructorRef(int i);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param s
     *            {@code String} to initialize from
     * @return the new number
     * @requires there exists n: NATURAL (s = TO_STRING(n))
     * @ensures s = TO_STRING(constructorRef)
     */
    protected abstract NaturalNumber constructorRef(String s);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param n
     *            {@code NaturalNumber} to initialize from
     * @return the new number
     * @ensures constructorRef = n
     */
    protected abstract NaturalNumber constructorRef(NaturalNumber n);

    /** Tests the no-argument constructor. */
    @Test
    public void testConstructorNoArgument() {
        NaturalNumber test = this.constructorTest();
        NaturalNumber ref = this.constructorRef();
        assertEquals(ref, test);
    }

    /** Tests the integer constructor. */
    @Test
    public void testConstructorInt() {
        NaturalNumber test = this.constructorTest(MEDIUM);
        NaturalNumber ref = this.constructorRef(MEDIUM);
        assertEquals(ref, test);
    }

    /** Tests the string constructor. */
    @Test
    public void testConstructorString() {
        NaturalNumber test = this.constructorTest(STR);
        NaturalNumber ref = this.constructorRef(STR);
        assertEquals(ref, test);
    }

    /** Tests the NaturalNumber constructor. */
    @Test
    public void testConstructorNaturalNumber() {
        NaturalNumber original = this.constructorRef(LARGE);
        NaturalNumber test = this.constructorTest(original);
        NaturalNumber ref = this.constructorRef(original);
        assertEquals(ref, test);
    }

    /** Tests the multiplyBy10 method. */
    @Test
    public void testMultiplyBy10() {
        NaturalNumber test = this.constructorTest(SMALL);
        NaturalNumber ref = this.constructorRef(SMALL);

        test.multiplyBy10(MULTIPLIER);
        ref.multiplyBy10(MULTIPLIER);

        assertEquals(ref, test);
    }

    /** Tests the divideBy10 method. */
    @Test
    public void testDivideBy10() {
        NaturalNumber test = this.constructorTest(SMALL);
        NaturalNumber ref = this.constructorRef(SMALL);

        int testRemainder = test.divideBy10();
        int refRemainder = ref.divideBy10();

        assertEquals(refRemainder, testRemainder);
        assertEquals(ref, test);
    }

    /** Tests the isZero method. */
    @Test
    public void testIsZero() {
        // Test when the number is zero
        NaturalNumber test = this.constructorTest(ZERO);
        NaturalNumber ref = this.constructorRef(ZERO);

        assertEquals(true, test.isZero());
        assertEquals(true, ref.isZero());

        // Test when the number is non-zero
        test = this.constructorTest(SMALL);
        ref = this.constructorRef(SMALL);

        assertEquals(false, test.isZero());
        assertEquals(false, ref.isZero());
    }
}
