package calculator.parser;

import calculator.domain.OperationType;

import java.util.List;

public class ParsingResult {
    private final String originalInput;
    private final OperationType operator;
    private final List<Double> numbers;

    public ParsingResult(String originalInput, OperationType operator, List<Double> numbers) {
        this.originalInput = originalInput;
        this.operator = operator;
        this.numbers = numbers;
    }

    // Getter들...
    public String getOriginalInput() { return originalInput; }
    public OperationType getOperator() { return operator; }
    public List<Double> getNumbers() { return numbers; }
}