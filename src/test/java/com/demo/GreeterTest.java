package com.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GreeterTest {

    private final Greeter greeter = new Greeter();

    @Test
    void testSaludar() {
        assertEquals("Hola, Isaac!", greeter.saludar("Isaac"));
    }

    @Test
    void testSaludarNombreVacio() {
        assertThrows(IllegalArgumentException.class, () -> greeter.saludar(""));
    }

    @Test
    void testSaludarNombreNulo() {
        assertThrows(IllegalArgumentException.class, () -> greeter.saludar(null));
    }
}
