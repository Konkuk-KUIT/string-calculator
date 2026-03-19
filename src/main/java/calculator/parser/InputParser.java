package calculator.parser;

import calculator.domain.OperationType;
import calculator.processor.*;
import java.util.*;

public class InputParser {
    // 1. 필요한 부품(Processor)들을 주입받거나 생성합니다.
    private final OperatorProcessor operatorProcessor;
    private final List<DelimiterProcessor> delimiterProcessors;
    private final StringSplitter splitter;
    private final StrToOperandConverter converter;

    public InputParser(OperatorProcessor operatorProcessor, List<DelimiterProcessor> delimiterProcessors) {
        this.operatorProcessor = operatorProcessor;
        this.delimiterProcessors = delimiterProcessors;
        this.splitter = new StringSplitter();
        this.converter = new StrToOperandConverter();
    }

    public ParsingResult parse(String input) {
        // [Step 0] 초기값 설정
        String current = input;
        Set<String> delimiterPool = new HashSet<>(Set.of(",", ":")); // 기본 구분자

        // [Step 1] 연산자 추출 및 문자열 정제 (Strip)
        OperationType operator = operatorProcessor.extract(current);
        current = operatorProcessor.strip(current);

        // [Step 2] 구분자 추출기 순회하며 구분자 수집 및 선언부 정제 (Strip)
        for (DelimiterProcessor processor : delimiterProcessors) {
            processor.extractTo(current, delimiterPool);
            current = processor.strip(current);
        }

        // [Step 3] 최종적으로 남은 '순수 숫자 문자열'을 수집된 모든 구분자로 쪼개기
        List<String> tokens = splitter.split(current, delimiterPool);

        // [Step 4] 쪼개진 문자들을 Operand(피연산자)로 변환 (이 과정에서 음수/숫자검증 발생)
        List<Double> numbers = converter.convert(tokens);

        // [Step 5] 원본 입력값과 파싱 결과를 DTO에 담아 반환
        return new ParsingResult(input, operator, numbers);
    }
}