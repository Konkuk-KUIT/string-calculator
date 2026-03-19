package calculator;

import java.util.HashMap;
import java.util.List;

/**
 * 진입점. 흐름 조율만 담당한다.
 * 파싱, 계산, 이력 관리를 직접 구현하지 말 것.
 * 각 책임은 별도 클래스에 위임할 것.
 */
public class StringCalculator {

    private final InputParser inputParser = new InputParser();
    private CalculationHistory history = new CalculationHistory(new HashMap<>());

    public double calculate(String input) {
        Double simpleResult = inputParser.simpleOperation(input);
        if(simpleResult != null)
            return simpleResult;
        double calculationResult = inputParser.executeCalculation(input);
        history = history.record(input, calculationResult);
        return calculationResult;
    }

    public List<String> getHistory() {
        return history.getValues();
    }
}
