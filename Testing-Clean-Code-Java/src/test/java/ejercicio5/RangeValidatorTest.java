package ejercicio5;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class RangeValidatorTest {

    private RangeValidator validator;

    @Before
    public void setUp() {
        validator = new RangeValidator();
    }

    @Test
    public void cincuentaEsValido() {
        assertTrue(validator.isValid(50));
    }

    @Test
    public void doscientosNoEsValido() {
        assertFalse(validator.isValid(200));
    }

    @Test
    public void cienEsValido() {
        assertTrue(validator.isValid(100));
    }

    @Test
    public void ceroNoEsValido() {
        assertFalse(validator.isValid(0));
    }
}
