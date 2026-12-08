import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest {
    FizzBuzz fb = new FizzBuzz();

    @Test
    void numberNotMultipleOf3ReturnsNumber() {
        assertEquals("1", fb.convert(1));
        assertEquals("2", fb.convert(2));
    }

    @Test
    void multipleOf3ReturnsFizz() {
        assertEquals("Fizz", fb.convert(3));
        assertEquals("Fizz", fb.convert(6));
        assertEquals("Fizz", fb.convert(9));
    }

    @Test
    void multipleOf5ReturnsBuzz() {
        assertEquals("Buzz", fb.convert(5));
        assertEquals("Buzz", fb.convert(10));
        assertEquals("Buzz", fb.convert(20));
    }

    @Test
    void multipleOf3And5ReturnsFizzBuzz() {
        assertEquals("FizzBuzz", fb.convert(15));
        assertEquals("FizzBuzz", fb.convert(30));
        assertEquals("FizzBuzz", fb.convert(45));
    }
}