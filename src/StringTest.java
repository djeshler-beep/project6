import static org.junit.Assert.assertEquals;
import org.junit.Test;

/** Demonstrates how to test four String methods using a swim event name. */
public class StringTest {

    /** Checks that length counts every character, including a space. */
    @Test
    public void lengthCountsTheSpace() {
        String event = "100 fly";
        // assertEquals takes the expected value first and the actual result second.
        assertEquals(7, event.length());
    }

    /** Checks the character at the first position after the space. */
    @Test
    public void charAtFindsFirstLetterOfStroke() {
        String event = "100 fly";
        // Index 0 is '1', index 3 is the space, and index 4 is 'f'.
        assertEquals('f', event.charAt(4));
    }

    /** Checks that substring extracts the distance from the event name. */
    @Test
    public void substringExtractsDistance() {
        String event = "100 fly";
        // The ending index is excluded, so this takes indices 0, 1, and 2.
        assertEquals("100", event.substring(0, 3));
    }

    /** Checks the result when the requested stroke is absent. */
    @Test
    public void indexOfReturnsMinusOneForMissingStroke() {
        String event = "100 fly";
        assertEquals(-1, event.indexOf("back"));
    }
}
