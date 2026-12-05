import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FizzBuzzTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

    @Test
    void matchesMultipleOf3And5() {
        assertTrue(fizzBuzz.matches(15));
        assertTrue(fizzBuzz.matches(30));
        assertTrue(fizzBuzz.matches(90));
    }

    @Test
    void doesNotMatchMultipleOf3Only() {
        assertFalse(fizzBuzz.matches(3));
        assertFalse(fizzBuzz.matches(9));
        assertFalse(fizzBuzz.matches(99));
    }

    @Test
    void doesNotMatchMultipleOf5Only() {
        assertFalse(fizzBuzz.matches(5));
        assertFalse(fizzBuzz.matches(10));
        assertFalse(fizzBuzz.matches(100));
    }

    @Test
    void doesNotMatchOtherNumbers() {
        assertFalse(fizzBuzz.matches(1));
        assertFalse(fizzBuzz.matches(2));
        assertFalse(fizzBuzz.matches(97));
    }

    @Test
    void resultIsFizzBuzz() {
        assertEquals("FizzBuzz", fizzBuzz.result());
    }
}
