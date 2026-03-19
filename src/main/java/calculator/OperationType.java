package calculator;

/**
 * 힌트: 연산자 종류를 나타내는 enum.
 * +, -, *, / 를 표현하고, 각 연산자에 맞는 계산을 수행할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public enum OperationType {
    PLUS { public double operate(double result, int number) {
        if(result == -1) return number;
        return result + number;
    }},

    MINUS { public double operate(double result, int number) {
        if(result == -1) return number;
        return result - number;}},

    MULTIPLY { public double operate(double result, int number) {
        if(result == -1) return number;
        return result * number;
    }},

    DIVIDE { public double operate(double result, int number) {
        if(result == -1) return number;
        if(number == 0) throw new IllegalArgumentException("0으로 나눌 수 없습니다");
        return result / number;
    }};

    public OperationType alterSymbol(String symbol) {
        switch(symbol.charAt(3)) {
            case '+' -> {return PLUS;}
            case '-' -> {return MINUS;}
            case '*'-> {return MULTIPLY;}
            case '/' -> {return DIVIDE;}
            default -> throw new IllegalArgumentException("지원하지 않는 연산자입니다");
        }
    }

    public abstract double operate(double result, int number);
}

