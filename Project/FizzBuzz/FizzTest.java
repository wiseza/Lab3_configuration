import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FizzTest {

    private final Fizz fizz = new Fizz();

    @Test
    void matchesMultipleOf3() {
        assertTrue(fizz.matches(3));
        assertTrue(fizz.matches(6));
        assertTrue(fizz.matches(99));
    }

    @Test
    void doesNotMatchNonMultipleOf3() {
        assertFalse(fizz.matches(1));
        assertFalse(fizz.matches(2));
        assertFalse(fizz.matches(5));
        assertFalse(fizz.matches(100));
    }

    @Test
    void matchesMultipleOf15BecauseItIsAlsoMultipleOf3() {
        assertTrue(fizz.matches(15));
        assertTrue(fizz.matches(30));
    }

    @Test
    void resultIsFizz() {
        assertEquals("Fizz", fizz.result());
    }
}

/*ผลการรันไฟล์ทดสอบ (JUnit 5.14.4) คอมไพล์และรันทดสอบ FizzTest.java และ BuzzTest.java (โดยแยกไฟล์ .class ไปคอมไพล์ใน /tmp เพื่อไม่ให้มีไฟล์ขยะในโปรเจค)

Found: 8 tests (FizzTest 4 เคส, BuzzTest 4 เคส)
Passed: 8 tests
Failed / Skipped: 0 */

/* run script 
# 1) คอมไพล์ไฟล์ทั้งหมดไปไว้ที่ /tmp/fizzbuzz_out
mkdir -p /tmp/fizzbuzz_out
javac -d /tmp/fizzbuzz_out \
  -cp "/home/lynxel/.vscode/extensions/vscjava.vscode-java-test-0.47.0/server/junit-jupiter-api_5.14.4.jar:/home/lynxel/.vscode/extensions/vscjava.vscode-java-test-0.47.0/server/org.apiguardian.api_1.1.2.jar:/home/lynxel/.vscode/extensions/vscjava.vscode-java-test-0.47.0/server/org.opentest4j_1.3.0.jar" \
  /home/lynxel/Lab3_configuration/Project/FizzBuzz/*.java

# 2) ดาวน์โหลด JUnit Console Standalone มาไว้ที่ /tmp (ทำครั้งเดียว)
curl -L -o /tmp/junit-platform-console-standalone.jar \
  https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar

# 3) สั่งรันเทสทั้งหมด
java -jar /tmp/junit-platform-console-standalone.jar execute --class-path /tmp/fizzbuzz_out --scan-class-path */