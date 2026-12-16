package org.example;

/**
 * Стани скінченого автомата для розпізнавання слова "TEST".
 */
public enum State {
    S0("0"),
    S1("1"),
    S2("2"),
    S3("3"),
    F("F");

    private final String label;

    State(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
