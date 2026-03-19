package calculator;

import java.util.List;

public class ParsedInput {
    private final List<Double> numbers;
    private final OperationType operationType;

    public ParsedInput(List<Double> numbers, OperationType operationType) {
        this.numbers = numbers;
        this.operationType = operationType;
    }

    public List<Double> getNumbers() {
        return numbers;
    }

    public OperationType getOperationType() {
        return operationType;
    }
}
