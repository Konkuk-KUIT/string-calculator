package calculator;

import java.util.List;

public class Calculator {
    public double calculate(ParsedInput parsedInput) {
        List<Double> numbers = parsedInput.getNumbers();

        if (numbers.size() == 1) {
            return numbers.get(0);
        }

        return numbers.stream()
                .reduce((a, b) -> parsedInput.getOperationType().apply(a, b))
                .orElse(0.0);
    }
}
