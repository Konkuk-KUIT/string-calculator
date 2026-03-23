package calculator;

import java.util.List;

/**
 * 진입점. 흐름 조율만 담당한다.
 * 파싱, 계산, 이력 관리를 직접 구현하지 말 것.
 * 각 책임은 별도 클래스에 위임할 것.
 */
public class StringCalculator {
    private final InputParser parser = new InputParser(); // 1. 문자열 해체
    private final CalculationHistory history = new CalculationHistory(); // 2. 이력 기록

    public double calculate(String input) { // 외부(사용자)에서 문자열이 들어옴
        ParsedInput parsed = parser.parse(input);
        Numbers numbers = parsed.getNumbers(); // 진짜로 계산해야 할 '숫자 뭉치(Numbers)'만 꺼냅

        if(numbers.isEmpty()) return 0; // 예외 상황 처리
        if(numbers.isSingle()) return numbers.getFirst(); // 예외 상황 처리 (숫자가 하나면 그냥 꺼내기)

        double result = numbers.calculateWith(parsed.getOperationType()); // 진짜 계산 시키기
        double formattedResult = formatDecimal(result); // 소숫점 예쁜형태로 만들기

        history.save(input + " = " + formattedResult);
        return formattedResult;

    }

    private double formatDecimal(double number) { // ex) 1.56 -> 15.6 -> 16 -> 1.6
        return Math.round(number * 10) / 10.0;
    }

    public List<String> getHistory() {
        return history.getHistory();
    }
}
