package calculator;

import java.util.Arrays;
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
        if (input == null || input.isBlank()) return 0.0;

        OperationType op = parser.parseOperator(input);
        double[] numbers = parser.parseNumbers(input);

        if (numbers.length == 0) return 0.0;

        double result = Arrays.stream(numbers)
                .reduce((a, b) -> op.calculate(a,b))
                .orElse(0.0);

        double finalResult = Math.round(result * 10) / 10.0;
        history.add(input, finalResult);
        return finalResult;
    }

    public List<String> getHistory() {
        return history.findAll();
    }
}
