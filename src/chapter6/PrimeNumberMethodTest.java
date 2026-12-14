package chapter6;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 * Demonstrates tests for the static isPrime method in the course's
 * PrimeNumberMethod class. Put this example in the same package as that class.
 */
public class PrimeNumberMethodTest {

    /** Checks the smallest prime, which is also the only even prime. */
    @Test
    public void twoIsPrime() {
        boolean actual = PrimeNumberMethod.isPrime(2);
        assertTrue(actual);
    }

    /** Checks that an odd number with no divisors between 1 and itself is prime. */
    @Test
    public void thirteenIsPrime() {
        assertTrue(PrimeNumberMethod.isPrime(13));
    }

    /** Checks an odd composite so an "all odd numbers are prime" bug would fail. */
    @Test
    public void squareOfSevenIsComposite() {
        // 49 has 7 as a divisor, so the expected answer is false.
        assertFalse(PrimeNumberMethod.isPrime(49));
    }
}
