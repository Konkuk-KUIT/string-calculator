package calculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * 진입점. 흐름 조율만 담당한다.
 * 파싱, 계산, 이력 관리를 직접 구현하지 말 것.
 * 각 책임은 별도 클래스에 위임할 것.
 */
public class StringCalculator {
    private final InputParser inputParser = new InputParser();
    private final CalculationHistory history = new CalculationHistory();

    public double calculate(String input) {
        InputParser.ParsedInput parsed = inputParser.parse(input);
        if (parsed.numbers().isEmpty()) {
            return 0;
        }
        if (parsed.numbers().size() == 1) {
            return recordAndReturn(parsed, parsed.numbers().get(0));
        }
        double calculated = calculateByOperation(parsed);
        double finalResult = formatResult(parsed.operationType(), calculated);
        return recordAndReturn(parsed, finalResult);
    }

    public List<String> getHistory() {
        return history.getRecentFirst();
    }

    private double formatResult(OperationType operationType, double result) {
        if (operationType != OperationType.DIVIDE) {
            return result;
        }
        BigDecimal rounded = BigDecimal.valueOf(result).setScale(1, RoundingMode.HALF_UP);
        return rounded.doubleValue();
    }

    private double calculateByOperation(InputParser.ParsedInput parsed) {
        double first = parsed.numbers().get(0);
        return parsed.numbers().stream()
            .skip(1)
            .reduce(first, (acc, next) -> parsed.operationType().apply(acc, next));
    }

    private double recordAndReturn(InputParser.ParsedInput parsed, double result) {
        history.add(parsed.originalInput(), result);
        return result;
    }
}
