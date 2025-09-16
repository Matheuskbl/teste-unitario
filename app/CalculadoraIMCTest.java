package app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraIMCTest {

    @Test
    void testCalculoIMC() {
        double imc = CalculadoraIMC.calcularIMC(70, 1.75);
        assertEquals(22.86, imc, 0.01);
    }

    @Test
    void testClassificacaoIMC() {
        assertEquals("Abaixo do peso", CalculadoraIMC.classificarIMC(17.0));
        assertEquals("Normal", CalculadoraIMC.classificarIMC(22.0));
        assertEquals("Sobrepeso", CalculadoraIMC.classificarIMC(27.0));
        assertEquals("Obesidade", CalculadoraIMC.classificarIMC(32.0));
    }

    @Test
    void testAlturaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> {
            CalculadoraIMC.calcularIMC(70, 0);
        });
    }
}
