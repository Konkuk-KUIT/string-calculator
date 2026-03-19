package calculator;

import java.util.List;

public class ParsedInput {
    private final OperationType operationType;
    private final List<Double> numbers;

    public ParsedInput(OperationType operationType, List<Double> numbers) {
        this.operationType = operationType;
        this.numbers = List.copyOf(numbers);
    }

    public double calculate() {
        if (numbers.isEmpty()) return 0;
        if (numbers.size() == 1) return numbers.get(0);

        double result = numbers.stream()
                .skip(1)
                .reduce(numbers.get(0), operationType::apply);

        return Math.round(result * 10.0) / 10.0;
    }
}