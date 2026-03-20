package calculator;

import java.util.List;

/**
 * 진입점. 흐름 조율만 담당한다.
 * 파싱, 계산, 이력 관리를 직접 구현하지 말 것.
 * 각 책임은 별도 클래스에 위임할 것.
 */
public class StringCalculator {

    private final InputParser inputParser;
    private final CalculationHistory calculationHistory;

    public StringCalculator() {
        this.inputParser = new InputParser();
        this.calculationHistory = new CalculationHistory();
    }

    public double calculate(String input) {
        if (input == null || input.isBlank()) {
            calculationHistory.add(input, 0);
            return 0;
        }
        InputParser.ParsedInput parsedInput = inputParser.parse(input);
        double result = parsedInput.operationType().calculate(parsedInput.numbers());
        double rounded = roundToFirstDecimal(result);
        calculationHistory.add(input, rounded);
        return rounded;
    }

    public List<String> getHistory() {
        return calculationHistory.getRecentFirst();
    }

    private double roundToFirstDecimal(double value) {
        return Math.round(value * 10.0) / 10.0;
    }
}
