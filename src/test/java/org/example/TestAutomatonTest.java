package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestAutomatonTest {

    private final TestAutomaton automaton = new TestAutomaton();

    @ParameterizedTest(name = "process(\"{0}\") -> {1}")
    @CsvSource({
            // Базові кейси з умови
            "abcTESTabc, F",
            "abcTES, S3",

            // Точний збіг та позиції слова TEST у рядку
            "TEST, F",
            "TEST123, F",
            "123TEST, F",
            "xxTESTyy, F",
            "TESTTEST, F",

            // Часткові префікси (неповне слово)
            "T, S1",
            "TE, S2",
            "TES, S3",
            "abcT, S1",
            "abcTE, S2",

            // Рядки без слова TEST та скидання стану
            "abcdef, S0",
            "TESA, S0",
            "TEAT, S1",
            "TESAT, S1",

            // Чутливість до регістру
            "test, S0",
            "Test, S0",
            "abcTestabc, S0",

            // Завдання 3*: перекриття префіксів, де наївний автомат не доходить до F
            "TTEST, F",
            "TTTEST, F",
            "TETEST, F",
            "TETETEST, F",
            "TTETEST, F",
            "TESTEST, F",
            "abTTESTcd, F",
            "abTETESTcd, F",

            // Неповні збіги після перекриття префіксів
            "TT, S1",
            "TET, S1",
            "TETE, S2",
            "TETES, S3"
    })
    void testAutomatonTransitions(String input, State expectedState) {
        assertEquals(expectedState, automaton.process(input));
    }

    @Test
    void testEmptyStringReturnsInitialState() {
        assertEquals(State.S0, automaton.process(""));
    }

    @Test
    void testNullInputReturnsInitialState() {
        assertEquals(State.S0, automaton.process(null));
    }
}
