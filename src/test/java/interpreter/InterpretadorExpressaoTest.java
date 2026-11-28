package interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterpretadorExpressaoTest {

    @Test
    void deveCalcularExpressaoSoma() {
        InterpretadorExpressao interpretador =
                new InterpretadorExpressoesAritmeticas("15 + 7");

        assertEquals(22.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoSubtracao() {
        InterpretadorExpressao interpretador =
                new InterpretadorExpressoesAritmeticas("18 - 5");

        assertEquals(13.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoMultiplicacao() {
        InterpretadorExpressao interpretador =
                new InterpretadorExpressoesAritmeticas("7 * 4");

        assertEquals(28.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoDivisao() {
        InterpretadorExpressao interpretador =
                new InterpretadorExpressoesAritmeticas("24 / 6");

        assertEquals(4.0, interpretador.interpretar());
    }

    @Test
    void deveCalcularExpressaoCombinada() {
        InterpretadorExpressao interpretador =
                new InterpretadorExpressoesAritmeticas("24 / 4 * 2 + 5 - 3");

        assertEquals(14.0, interpretador.interpretar());
    }

    @Test
    void deveRetornarExcecaoElementoInvalido() {
        try {
            InterpretadorExpressao interpretador =
                    new InterpretadorExpressoesAritmeticas("5 ^ 3");

            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão com elemento inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoInvalida() {
        try {
            InterpretadorExpressao interpretador =
                    new InterpretadorExpressoesAritmeticas("9 +");

            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Expressão inválida", e.getMessage());
        }
    }
}