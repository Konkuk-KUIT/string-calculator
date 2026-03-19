package calculator;

import java.util.Arrays;
import java.util.List;

/**
 * 진입점. 흐름 조율만 담당한다.
 * 파싱, 계산, 이력 관리를 직접 구현하지 말 것.
 * 각 책임은 별도 클래스에 위임할 것.
 */
public class StringCalculator {

    private CalculationHistory history = new CalculationHistory();

    public double calculate(String input) {
        InputParser inputParser = new InputParser();
        if (input == null || input.equals("")) {return 0;}
        if (input.length() == 1) { return Double.parseDouble(input); }


        //inputParser한테서 연산 , 값들을 파싱해서 들고옴
        double[] numbers = inputParser.extractNum(input);
        OperationType op = inputParser.extractOp(input);

        //들고온 값들을 OperationType의 추상메서드에게 넘겨서 result에 담음
        double result = Arrays.stream(numbers)
                              .reduce((x, y) -> op.apply(x, y))
                              .getAsDouble();

        history.addHistory(input + "="+ result);

        return result;
    }

    public List<String> getHistory() {
        return history.getHistory();
    }
}
