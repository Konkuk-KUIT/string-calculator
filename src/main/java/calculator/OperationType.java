package calculator;

import java.util.Arrays;
import java.util.function.DoubleBinaryOperator;

/**
 * 힌트: 연산자 종류를 나타내는 enum.
 * +, -, *, / 를 표현하고, 각 연산자에 맞는 계산을 수행할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public enum OperationType {
    PLUS("+", (a, b)-> a + b),
    MINUS("-", (a, b) -> a - b),
    MULTIPLY("*", (a, b) -> a * b),
    DIVIDE("/", (a, b) -> divide(a, b));

    private final String symbol;
    private final DoubleBinaryOperator operator;

    OperationType(String symbol, DoubleBinaryOperator operator) {
        this.symbol = symbol;
        this.operator = operator;
    }

    public static OperationType from(String symbol){ // 연산 종류 파악
        return Arrays.stream(values()) // values 가 enum의 목록이니까 OperationType[] 배열이겠거니 (밑에서 타입추론에 활용)
                .filter(op -> op.symbol.equals(symbol)) // 타입추론으로 op라고 임의로 써도 OperationType 임을 유추해 냄.
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("지원하지 않는 연산자입니다"));
    }

    public double apply(double a, double b) { // 계산 인자 전달
        return operator.applyAsDouble(a, b);
    }

    private static double divide(double a, double b) {
        if(b ==0){
            throw new IllegalArgumentException("0으로 나눌 수 없습니다");
        }
        return a / b;
    }
}
