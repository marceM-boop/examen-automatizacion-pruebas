package com.iplacex.tests;

import com.iplacex.app.Calculadora;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite de Pruebas de Integración: Valida el flujo completo de operaciones encadenadas.
 */
@Tag("integracion")
public class CalculadoraIntegracionTest {

    @Test
    @DisplayName("Flujo integrado: Cálculo de compra y división en cuotas")
    void testFlujoCalculoCompraYCuotas() {
        Calculadora calc = new Calculadora();

        // Paso 1: Sumar dos productos
        int subtotal = calc.sumar(12000, 8000);
        assertEquals(20000, subtotal);

        // Paso 2: Agregar cargo de envío al subtotal
        int totalConEnvio = calc.sumar(subtotal, 4000);
        assertEquals(24000, totalConEnvio);

        // Paso 3: Dividir el total en 3 cuotas sin interés
        int valorCuota = calc.dividir(totalConEnvio, 3);
        assertEquals(8000, valorCuota, "Cada cuota debe ser de 8000");
    }
}
