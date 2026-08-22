package ejercicio2;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class FizzBuzzTest {

    private FizzBuzz fizzBuzz;

    @Before
    public void setUp() {
        fizzBuzz = new FizzBuzz();
    }

    @Test
    public void devuelveNumeroCuandoNoEsMultiploDeTresNiCinco() {
        List<String> numbers = fizzBuzz.getNumbers();

        assertEquals("1", numbers.get(0));
        assertEquals("2", numbers.get(1));
        assertEquals("7", numbers.get(6));
    }

    @Test
    public void devuelveFizzCuandoEsMultiploDeTres() {
        List<String> numbers = fizzBuzz.getNumbers();

        assertEquals("Fizz", numbers.get(2));
        assertEquals("Fizz", numbers.get(5));
        assertEquals("Fizz", numbers.get(8));
    }

    @Test
    public void devuelveBuzzCuandoEsMultiploDeCinco() {
        List<String> numbers = fizzBuzz.getNumbers();

        assertEquals("Buzz", numbers.get(4));
        assertEquals("Buzz", numbers.get(9));
        assertEquals("Buzz", numbers.get(19));
    }

    @Test
    public void devuelveFizzBuzzCuandoEsMultiploDeTresYCinco() {
        List<String> numbers = fizzBuzz.getNumbers();

        assertEquals("FizzBuzz", numbers.get(14));
        assertEquals("FizzBuzz", numbers.get(29));
        assertEquals("FizzBuzz", numbers.get(59));
    }
}
