package calculator;

/**
 * 힌트: 연산자 종류를 나타내는 enum.
 * +, -, *, / 를 표현하고, 각 연산자에 맞는 계산을 수행할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public enum OperationType {
    ADD,
    SUBTRACT,
    MULTIPLY,
    DIVIDE;

    public double apply(double a, double b) {
        if (this == ADD) {
            return a + b;
        }
        if (this == SUBTRACT) {
            return a - b;
        }
        if (this == MULTIPLY) {
            return a * b;
        }
        if (b == 0) {
            throw new IllegalArgumentException("0으로 나눌 수 없습니다");
        }
        return a / b;
    }

    public static OperationType fromString(String operator) {
        if ("+".equals(operator)) {
            return ADD;
        }
        if ("-".equals(operator)) {
            return SUBTRACT;
        }
        if ("*".equals(operator)) {
            return MULTIPLY;
        }
        if ("/".equals(operator)) {
            return DIVIDE;
        }
        throw new IllegalArgumentException("지원하지 않는 연산자입니다");
    }
}
