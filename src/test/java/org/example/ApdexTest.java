// Caike Dametto, RM558614
package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ApdexTest {

    private Apdex apdex;

    private static final float TOTAL_AMOSTRAS = 558614;

    @BeforeEach
    public void inicializar() {
        this.apdex = new Apdex();
    }

    @Test
    public void deveCalcularApdexExcelente() {
        float satisfatorio = 525000;
        float toleravel = 12000;
        float esperado = 0.951f;

        float resultado = apdex.calcular(satisfatorio, toleravel, TOTAL_AMOSTRAS);

        assertEquals(esperado, resultado, 0.001);
    }

    @Test
    public void deveCalcularApdexBom() {
        float satisfatorio = 500000;
        float toleravel = 5000;
        float esperado = 0.900f;

        float resultado = apdex.calcular(satisfatorio, toleravel, TOTAL_AMOSTRAS);

        assertEquals(esperado, resultado, 0.001);
    }

    @Test
    public void deveCalcularApdexRazoavel() {
        float satisfatorio = 410000;
        float toleravel = 18000;
        float esperado = 0.750f;

        float resultado = apdex.calcular(satisfatorio, toleravel, TOTAL_AMOSTRAS);

        assertEquals(esperado, resultado, 0.001);
    }

    @Test
    public void deveCalcularApdexRuim() {
        float satisfatorio = 330000;
        float toleravel = 10000;
        float esperado = 0.600f;

        float resultado = apdex.calcular(satisfatorio, toleravel, TOTAL_AMOSTRAS);

        assertEquals(esperado, resultado, 0.001);
    }

    @Test
    public void deveCalcularApdexInaceitavel() {
        float satisfatorio = 250000;
        float toleravel = 2000;
        float esperado = 0.449f;

        float resultado = apdex.calcular(satisfatorio, toleravel, TOTAL_AMOSTRAS);

        assertEquals(esperado, resultado, 0.001);
    }
}