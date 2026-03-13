package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    private Calculadora calc;

    @BeforeEach

    public void inicioPruebas() {

        calc = new Calculadora(30, 10);
    }

    @AfterEach

    public void finPruebas() {

        calc = null;
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5})

    public void testSumaConValueSource(int num) {

        Calculadora calc = new Calculadora(num, 5);

        int valorEsperado = num  + 5;
        int valorDevouelto = calc.suma();

        assertEquals(valorEsperado, valorDevouelto);
    }

    @ParameterizedTest
    @CsvSource({
            "1, 2, 3",
            "4, 5, 9",
            "-1, -2, -3",
            "0, 0, 0"
    })

    public void testSumaConCvs(int a, int b, int valorEsperado) {

        Calculadora calc = new Calculadora(a, b);
        int valorDevuelto = calc.suma();

        assertEquals(valorEsperado, valorEsperado);
    }

    @Test
    void suma() {

        int valorObtenido = calc.suma();

        assertEquals(40, valorObtenido);
    }

    @Test
    void resta() {

        int valorObtenido = calc.resta();

        assertEquals(20, valorObtenido);
    }

    @Test
    void multiplica() {

        int valorObtenido = calc.multiplica();

        assertEquals(300, valorObtenido);
    }

    @Test
    void divide() {

        int valorObtenido = calc.divide();

        assertEquals(3, valorObtenido);
    }
}