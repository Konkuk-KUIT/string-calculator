package calculator;

import static java.lang.Math.round;

/**
 * 힌트: 입력 문자열 파싱을 담당하는 클래스.
 * 구분자 추출, 숫자 토큰 분리, 연산자 추출 등을 여기서 처리할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class InputParser {

    private final InputSeparator separator = new InputSeparator();
    private OperationType operationType = OperationType.PLUS;

    public Double simpleOperation(String input) {
        if(input == null || input.isEmpty())
            return 0.0;
        if(input.matches("^-?\\d+(\\.[0-9]+)?$"))
            return Double.parseDouble(input);
        return null;
    }

    public double executeCalculation(String input) {
        double output = -1;
        input = enrollSymbol(input);
        String[] numberList = separator.extractNumbers(input);
        for(String element : numberList) {
            int number = ValidateNumber(element);
            output = operationType.operate(output, number);
        }
        return Math.round((output * 10)) / 10.0;
    }

    private int ValidateNumber(String input) {
        int value;
        try {
            value = Integer.parseInt(input);
        } catch(NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다");
        }
        if(value < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다");
        return value;
    }

    private String enrollSymbol(String input) {
        if(input.matches("^op=.[|].*$")) {
            String symbol = input.substring(0, 5);
            operationType = operationType.alterSymbol(symbol);
            return input.substring(5);
        }
        if(input.matches("^//.\\s.*")) {
            String symbol = input.substring(0, 4);
            separator.addSeparator(symbol);
            return input.substring(4);
        }
        return input;
    }
}
