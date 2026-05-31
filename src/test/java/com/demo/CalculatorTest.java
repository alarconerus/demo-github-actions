package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testSumar() {
        assertEquals(5, calculator.sumar(2, 3));
    }

    @Test
    void testRestar() {
        assertEquals(1, calculator.restar(3, 2));
    }

    @Test
    void testMultiplicar() {
        assertEquals(6, calculator.multiplicar(2, 3));
    }

    @Test
    void testDividir() {
        assertEquals(2.5, calculator.dividir(5, 2));
    }

    @Test
    void testDividirEntreCero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.dividir(5, 0));
    }
}
