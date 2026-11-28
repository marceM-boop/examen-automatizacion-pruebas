package com.iplacex.tests;

import com.iplacex.app.Calculadora;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite de Pruebas Unitarias: Valida métodos de forma aislada.
 */
@Tag("unitaria")
public class CalculadoraUnitTest {

    private Calculadora calc;

    // Fixture: Reinicia el objeto antes de cada test para garantizar idempotencia
    @BeforeEach
    void setUp() {
        calc = new Calculadora();
    }

    @Test
    @DisplayName("Debe sumar correctamente dos números enteros")
    void testSumar() {
        assertEquals(15, calc.sumar(10, 5), "La suma de 10 + 5 debe ser 15");
    }

    @Test
    @DisplayName("Debe lanzar excepción al dividir por cero")
    void testDividirPorCero() {
        assertThrows(IllegalArgumentException.class, () -> calc.dividir(10, 0),
                "Dividir por cero debe lanzar IllegalArgumentException");
    }
}
