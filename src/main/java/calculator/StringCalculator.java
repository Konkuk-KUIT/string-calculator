package calculator;

import calculator.domain.CalculationHistory;
import calculator.domain.CalculationResult;
import calculator.domain.InputString;
import calculator.parser.InputParser;
import calculator.parser.ParsingResult;
import calculator.processor.CustomDelimiterProcessor;
import calculator.processor.DefaultOperatorProcessor;

import java.util.List;

/**
 * 진입점. 흐름 조율만 담당한다.
 * 원시값 포장 객체와 도메인 모델을 활용하여 비즈니스 로직을 수행한다.
 */
public class StringCalculator {
    private final InputParser inputParser;
    private final CalculationHistory history;

    public StringCalculator() {
        // 부품들을 조립하는 로직을 생성자로 모음
        this.inputParser = new InputParser(
                new DefaultOperatorProcessor(),
                List.of(new CustomDelimiterProcessor())
        );
        this.history = new CalculationHistory();
    }

    public double calculate(String input) {
        // [1] 입력값 포장 및 검증
        InputString inputString = new InputString(input);

        // [2] 공백/null 케이스 조기 반환
        if (inputString.isEmpty()) {
            return 0.0;
        }

        // [3] 파싱 수행
        ParsingResult parsingResult = inputParser.parse(inputString.getValue());

        // [4] 연산 수행
        double rawResult = parsingResult.getOperator().calculate(parsingResult.getNumbers());

        // [5] 결과값 포장
        CalculationResult calculationResult = new CalculationResult(rawResult);
        double finalValue = calculationResult.getValue();

        // [6] 이력 저장
        history.save(input, finalValue);

        return finalValue;
    }

    public List<String> getHistory() {
        // CalculationHistory(일급 컬렉션)에 위임하여 최근순으로 반환
        return history.getRecentLogs();
    }
}
