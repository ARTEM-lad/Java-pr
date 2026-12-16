package org.example;

/**
 * Скінчений автомат (FSM) для розпізнавання підрядка "TEST" у вхідному рядку.
 * Враховує перекриття префіксів (наприклад, "TTEST", "TETEST") для коректного переходу у стан F.
 */
public class TestAutomaton {

    /**
     * Послідовно обробляє кожен символ рядка та повертає кінцевий стан автомата.
     *
     * @param input вхідний рядок довільної довжини
     * @return кінцевий {@link State} після завершення обробки рядка
     */
    public State process(String input) {
        State currentState = State.S0;
        if (input == null) {
            return currentState;
        }

        for (int i = 0; i < input.length(); i++) {
            currentState = nextState(currentState, input.charAt(i));
        }
        return currentState;
    }

    /**
     * Визначає наступний стан автомата на основі поточного стану та вхідного символу.
     *
     * @param state поточний стан
     * @param ch    черговий символ рядка
     * @return наступний стан
     */
    public State nextState(State state, char ch) {
        return switch (state) {
            case S0 -> (ch == 'T') ? State.S1 : State.S0;
            case S1 -> {
                if (ch == 'E') {
                    yield State.S2;
                } else if (ch == 'T') {
                    // Залишаємось у S1, якщо зустріли повторне 'T' (наприклад, "TTEST")
                    yield State.S1;
                } else {
                    yield State.S0;
                }
            }
            case S2 -> {
                if (ch == 'S') {
                    yield State.S3;
                } else if (ch == 'T') {
                    // Повертаємось у S1 замість S0, бо 'T' може починати нове "TEST" (наприклад, "TETEST")
                    yield State.S1;
                } else {
                    yield State.S0;
                }
            }
            case S3 -> (ch == 'T') ? State.F : State.S0;
            case F -> State.F;
        };
    }
}
