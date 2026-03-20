package calculator;

import java.math.BigDecimal;
import java.util.List;

/**
 * 진입점. 흐름 조율만 담당한다.
 * 파싱, 계산, 이력 관리를 직접 구현하지 말 것.
 * 각 책임은 별도 클래스에 위임할 것.
 */
public class StringCalculator {
    private final InputParser inputParser = new InputParser();
    private final CalculationHistory calculationHistory = new CalculationHistory();

    public double calculate(String input) {
        OperationType operationType = inputParser.parseOperationType(input);
        List<Double> numbers = inputParser.parseNumbers(input);
        double result = operationType.calculate(numbers);

        String safeInput = input == null ? "" : input;
        String formattedResult = BigDecimal.valueOf(result)
                .stripTrailingZeros()
                .toPlainString();

        calculationHistory.addHistory(safeInput + " = " + formattedResult);
        return result;
    }

    public List<String> getHistory() {
        return calculationHistory.getRecentHistory();
    }
}
