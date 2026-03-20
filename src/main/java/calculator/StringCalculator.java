package calculator;

import java.util.List;

/**
 * 진입점. 흐름 조율만 담당한다.
 * 파싱, 계산, 이력 관리를 직접 구현하지 말 것.
 * 각 책임은 별도 클래스에 위임할 것.
 */
public class StringCalculator {

    private final InputParser parser = new InputParser();
    private final CalculationHistory history = new CalculationHistory();

    public double calculate(String input) {
        List<Double> numbers = parser.parseNumbers(input);
        OperationType operator = parser.parseOperator(input);

        double result = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            result = operator.calculate(result, numbers.get(i));
        }

        result = Math.round(result * 10) / 10.0; // 소수점 첫째자리 처리
        history.add(input, result);
        return result;
    }

    public List<String> getHistory() {
        return history.findAll();
    }
}
