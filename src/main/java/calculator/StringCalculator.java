package calculator;

import java.util.List;
import java.util.Scanner;

/**
 * 진입점. 흐름 조율만 담당한다.
 * 파싱, 계산, 이력 관리를 직접 구현하지 말 것.
 * 각 책임은 별도 클래스에 위임할 것.
 */
public class StringCalculator {
    InputParser inputParser = new InputParser();
    CalculationHistory history = new CalculationHistory();
    CalculateInfo calculateinfo;

    public double calculate(String input) {
        calculateinfo = inputParser.checkNumber(input);
        double result = calculateinfo.calculate();
        history.addResult(input);
        return result;
    }

    public List<String> getHistory() {
        return history.viewResult();
    }
}
