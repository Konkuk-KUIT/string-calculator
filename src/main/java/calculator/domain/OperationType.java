package calculator.domain;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;

public enum OperationType {
    PLUS("+", Double::sum),
    MINUS("-", (a, b) -> a - b),
    MULTIPLY("*", (a, b) -> a * b),
    DIVIDE("/", (a, b) -> {
        if (b == 0) {
            throw new IllegalArgumentException("0으로 나눌 수 없습니다.");
        }
        return a / b;
    });

    private final String symbol;
    private final BinaryOperator<Double> expression;

    OperationType(String symbol, BinaryOperator<Double> expression) {
        this.symbol = symbol;
        this.expression = expression;
    }

    public static OperationType fromSymbol(String symbol) {
        return Arrays.stream(values())
                .filter(op -> op.symbol.equals(symbol))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("지원하지 않는 연산자입니다: " + symbol));
    }


    public double calculate(List<Double> numbers) {
        if (numbers.size() == 1) {
            return numbers.get(0);
        }

        return numbers.stream()
                .reduce(expression)
                .orElse(0.0);
    }
}