package interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CorridaTest {

    @Test
    void deveCalcularValorComFormula() {
        Corrida corrida = new Corrida();

        corrida.setDistancia(8.0);
        corrida.setBandeirada(6.0);

        assertEquals(30.0, corrida.calcularValor());
    }
}