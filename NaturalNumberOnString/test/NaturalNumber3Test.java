import components.naturalnumber.NaturalNumber;
import components.naturalnumber.NaturalNumber1L;

/**
 * Customized JUnit test fixture for {@code NaturalNumber3}.
 *
 * Author: Haresh Murugesan and Xiansheng Dou
 */
public class NaturalNumber3Test extends NaturalNumberTest {

    @Override
    protected final NaturalNumber constructorTest() {
        // Create a test instance of NaturalNumber3 using no-argument constructor
        return new NaturalNumber3();
    }

    @Override
    protected final NaturalNumber constructorTest(int i) {
        // Create a test instance of NaturalNumber3 using the int constructor
        return new NaturalNumber3(i);
    }

    @Override
    protected final NaturalNumber constructorTest(String s) {
        // Create a test instance of NaturalNumber3 using the String constructor
        return new NaturalNumber3(s);
    }

    @Override
    protected final NaturalNumber constructorTest(NaturalNumber n) {
        // Create a test instance of NaturalNumber3 using the NaturalNumber constructor
        return new NaturalNumber3(n);
    }

    @Override
    protected final NaturalNumber constructorRef() {
        // Create a reference instance of NaturalNumber1L using no-argument constructor
        return new NaturalNumber1L();
    }

    @Override
    protected final NaturalNumber constructorRef(int i) {
        // Create a reference instance of NaturalNumber1L using the int constructor
        return new NaturalNumber1L(i);
    }

    @Override
    protected final NaturalNumber constructorRef(String s) {
        // Create a reference instance of NaturalNumber1L using the String constructor
        return new NaturalNumber1L(s);
    }

    @Override
    protected final NaturalNumber constructorRef(NaturalNumber n) {
        // Create a reference instance of NaturalNumber1L using the
        // NaturalNumber constructor
        return new NaturalNumber1L(n);
    }

}
