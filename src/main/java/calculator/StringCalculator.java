package calculator;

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
        if (input == null || input.isEmpty()) return 0; // 빈 문자열 혹은 null 값에 대해 0.0 반환
        ParsedData parsedData = inputParser.parseInput(input);

        double result = parsedData.numbers().stream()
                .reduce(parsedData.operationType()::calculate)
                .orElse(0.0);

        calculationHistory.addHistory(input + " = " + result); // 연산 이력 저장
        return result;
    }

    public List<String> getHistory() {
        return calculationHistory.getHistory();
    }
}
