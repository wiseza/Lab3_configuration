import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BuzzTest {

    private final Buzz buzz = new Buzz();

    @Test
    void matchesMultipleOf5() {
        assertTrue(buzz.matches(5));
        assertTrue(buzz.matches(10));
        assertTrue(buzz.matches(100));
    }

    @Test
    void doesNotMatchNonMultipleOf5() {
        assertFalse(buzz.matches(1));
        assertFalse(buzz.matches(3));
        assertFalse(buzz.matches(9));
        assertFalse(buzz.matches(99));
    }

    @Test
    void matchesMultipleOf15BecauseItIsAlsoMultipleOf5() {
        assertTrue(buzz.matches(15));
        assertTrue(buzz.matches(90));
    }

    @Test
    void resultIsBuzz() {
        assertEquals("Buzz", buzz.result());
    }
}

/*ผลการรันไฟล์ทดสอบ (JUnit 5.14.4) คอมไพล์และรันทดสอบ FizzTest.java และ BuzzTest.java (โดยแยกไฟล์ .class ไปคอมไพล์ใน /tmp เพื่อไม่ให้มีไฟล์ขยะในโปรเจค)

Found: 8 tests (FizzTest 4 เคส, BuzzTest 4 เคส)
Passed: 8 tests
Failed / Skipped: 0 */