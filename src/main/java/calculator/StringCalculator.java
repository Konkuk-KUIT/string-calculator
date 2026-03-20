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
        if (isInvalidInput(input)) return 0; //

        String opSymbol = parser.parseOperator(input);
        List<Double> numbers = parser.parseNumbers(input);

        double result = performCalculation(opSymbol, numbers);
        double finalResult = Math.round(result * 10) / 10.0; // 소수점 첫째 자리까지

        history.add(input, finalResult);
        return finalResult;
    }

    public List<String> getHistory() {
        return history.getHistory(); //
    }

    private boolean isInvalidInput(String input) {
        return input == null || input.isBlank(); //
    }

    private double performCalculation(String opSymbol, List<Double> numbers) {
        if (numbers.isEmpty()) return 0; //

        OperationType operation = OperationType.from(opSymbol);
        return numbers.stream()
                .reduce(operation::apply)
                .orElse(0.0); //
    }
}