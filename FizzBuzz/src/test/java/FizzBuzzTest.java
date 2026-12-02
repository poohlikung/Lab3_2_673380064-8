
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FizzBuzzTest {

    @Test
    void shouldReturnFizzWhenNumberIsDivisibleBy3() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    void shouldReturnBuzzWhenNumberIsDivisibleBy5() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    void shouldReturnFizzBuzzWhenNumberIsDivisibleBy3And5() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }

    @Test
    void shouldReturnNumberWhenNotDivisibleBy3Or5() {
        assertEquals("7", FizzBuzz.convert(7));
    }
}

