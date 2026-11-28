package com.iplacex.tests;

import com.iplacex.app.Calculadora;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@Tag("aceptacion")
public class CalculadoraAcceptanceTest {

    @Test
    @DisplayName("Criterio de Aceptacion CA-01: Cierre contable")
    void testCriterioAceptacionCierreContable() {
        Calculadora sistema = new Calculadora();
        int ingresos = sistema.sumar(50000, 30000);
        int resultadoNeto = sistema.dividir(ingresos, 2);
        assertEquals(40000, resultadoNeto);
    }
}
