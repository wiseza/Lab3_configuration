import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class MainTest {

    @Test
    void returnsNumberWhenNotMultipleOf3Or5() {
        assertEquals("1", Main.convert(1));
        assertEquals("2", Main.convert(2));
        assertEquals("4", Main.convert(4));
        assertEquals("98", Main.convert(98));
    }

    @Test
    void returnsFizzWhenMultipleOf3() {
        assertEquals("Fizz", Main.convert(3));
        assertEquals("Fizz", Main.convert(9));
        assertEquals("Fizz", Main.convert(99));
    }

    @Test
    void returnsBuzzWhenMultipleOf5() {
        assertEquals("Buzz", Main.convert(5));
        assertEquals("Buzz", Main.convert(10));
        assertEquals("Buzz", Main.convert(100));
    }

    @Test
    void returnsFizzBuzzWhenMultipleOf3And5() {
        assertEquals("FizzBuzz", Main.convert(15));
        assertEquals("FizzBuzz", Main.convert(30));
        assertEquals("FizzBuzz", Main.convert(90));
    }

    @Test
    void fizzBuzzHasPriorityOverFizzAndBuzz() {
        assertNotEquals("Fizz", Main.convert(45));
        assertNotEquals("Buzz", Main.convert(45));
        assertEquals("FizzBuzz", Main.convert(45));
    }

    @Test
    void boundaryValues1And100() {
        assertEquals("1", Main.convert(1));
        assertEquals("Buzz", Main.convert(100));
    }

    @Test
    void countsOfEachKindFrom1To100() {
        int fizz = 0, buzz = 0, fizzBuzz = 0, numbers = 0;
        for (int i = 1; i <= 100; i++) {
            String s = Main.convert(i);
            if (s.equals("Fizz")) fizz++;
            else if (s.equals("Buzz")) buzz++;
            else if (s.equals("FizzBuzz")) fizzBuzz++;
            else numbers++;
        }
        assertEquals(27, fizz);
        assertEquals(14, buzz);
        assertEquals(6, fizzBuzz);
        assertEquals(53, numbers);
    }

    @Test
    void mainPrints100LinesInOrder() {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            Main.main(new String[0]);
        } finally {
            System.setOut(original);
        }
        String[] lines = buffer.toString().trim().split("\\R");
        assertEquals(100, lines.length);
        assertEquals("1", lines[0]);
        assertEquals("Fizz", lines[2]);
        assertEquals("Buzz", lines[4]);
        assertEquals("FizzBuzz", lines[14]);
        assertEquals("Buzz", lines[99]);
    }
}
