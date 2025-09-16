package app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConversorTemperaturaTest {

    @Test
    void testCelsiusParaFahrenheit() {
        assertEquals(32.0, ConversorTemperatura.celsiusParaFahrenheit(0), 0.001);
        assertEquals(212.0, ConversorTemperatura.celsiusParaFahrenheit(100), 0.001);
        assertEquals(-40.0, ConversorTemperatura.celsiusParaFahrenheit(-40), 0.001);
    }

    @Test
    void testFahrenheitParaCelsius() {
        assertEquals(0.0, ConversorTemperatura.fahrenheitParaCelsius(32), 0.001);
        assertEquals(100.0, ConversorTemperatura.fahrenheitParaCelsius(212), 0.001);
        assertEquals(-40.0, ConversorTemperatura.fahrenheitParaCelsius(-40), 0.001);
    }
}
