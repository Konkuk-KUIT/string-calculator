package calculator;

/**
 * 힌트: 연산자 종류를 나타내는 enum.
 * +, -, *, / 를 표현하고, 각 연산자에 맞는 계산을 수행할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public enum OperationType {
    ADD("+"),
    SUBTRACT("-"),
    MULTIPLY("*"),
    DIVIDE("/");

    public final String operator;

    OperationType(String operator) {
        this.operator = operator;
    }

    public static OperationType selectOperator(String input) {
        if(input.equals(ADD.operator)) return ADD;
        if(input.equals(SUBTRACT.operator)) return SUBTRACT;
        if(input.equals(MULTIPLY.operator)) return MULTIPLY;
        if(input.equals(DIVIDE.operator)) return DIVIDE;
        throw new IllegalArgumentException("지원하지 않는 연산자입니다.");
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
