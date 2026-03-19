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
        // 숫자가 없는 경우 0 반환
        if (parsed.numbers().isEmpty()) {
            return 0;
        }
        // 숫자가 하나인 경우 해당 숫자 반환
        if (parsed.numbers().size() == 1) {
            return recordAndReturn(parsed, parsed.numbers().get(0));
        }
        // 숫자가 여러 개인 경우 계산 수행
        double calculated = calculateByOperation(parsed);
        // 나누기 연산인 경우 결과를 소수점 첫째 자리까지 반올림
        double finalResult = formatResult(parsed.operationType(), calculated);
        return recordAndReturn(parsed, finalResult);
    }

    public List<String> getHistory() {
        return history.getRecentFirst();
    }
    // 반올림
    private double formatResult(OperationType operationType, double result) {
        if (operationType != OperationType.DIVIDE) {
            return result;
        }
        BigDecimal rounded = BigDecimal.valueOf(result).setScale(1, RoundingMode.HALF_UP);
        return rounded.doubleValue();
    }

    // 계산 수행. stream 사용. reduce로 누적 계산. 첫 번째 숫자를 초기값으로 사용.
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
