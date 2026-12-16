package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TestAutomaton automaton = new TestAutomaton();

        String[] examples = {
                "abcTESTabc",
                "abcTES",
                "TTEST",
                "TETEST",
                "abcdef"
        };

        for (String example : examples) {
            System.out.println("\"" + example + "\" -> " + automaton.process(example));
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть рядок для перевірки: ");
        if (scanner.hasNextLine()) {
            String userInput = scanner.nextLine();
            System.out.println("Кінцевий стан: " + automaton.process(userInput));
        }
    }
}
