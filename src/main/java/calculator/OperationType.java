package calculator;

import java.util.Arrays;
import java.util.function.DoubleBinaryOperator;

/**
 * 힌트: 연산자 종류를 나타내는 enum.
 * +, -, *, / 를 표현하고, 각 연산자에 맞는 계산을 수행할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */

// Lambda 사용
public enum OperationType {
    ADD("+", (a, b) -> a + b),
    SUBTRACT("-", (a, b) -> a - b),
    MULTIPLY("*", (a, b) -> a * b),
    DIVIDE("/", (a, b) -> {
        if (b == 0) {
            throw new IllegalArgumentException("0으로 나눌 수 없습니다."); // 예외 처리
        }
        return a / b;
    });

    private final String symbol;
    private final DoubleBinaryOperator operator;

    OperationType(String symbol, DoubleBinaryOperator operator) {
        this.symbol = symbol;
        this.operator = operator;
    }

    // 문자열로 상수 찾기 - Stream 사용
    public static OperationType from(String symbol) {
        return Arrays.stream(values())
                .filter(type -> type.symbol.equals(symbol))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("지원하지 않는 연산자입니다: " + symbol)); // 예외 처리
    }

    // 실제 계산 진행
    public double apply(double a, double b) {
        return operator.applyAsDouble(a, b);
    }
}