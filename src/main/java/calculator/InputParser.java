package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 힌트: 입력 문자열 파싱을 담당하는 클래스.
 * 구분자 추출, 숫자 토큰 분리, 연산자 추출 등을 여기서 처리할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
// 입력 문자열을 파싱하여 연산자, 숫자 리스트, 원본 입력을 포함하는 ParsedInput 객체를 반환.
public class InputParser {
    public ParsedInput parse(String input) {
        String normalized = normalize(input);
        if (normalized.isEmpty()) {
            return new ParsedInput(OperationType.ADD, List.of(), normalized);
        }

        ParsedHeader header = parseHeader(normalized);
        if (header.numberSection().isEmpty()) {
            return new ParsedInput(header.operationType(), List.of(), normalized);
        }

        List<Double> numbers = parseNumbers(header);
        validateNoNegative(numbers);
        return new ParsedInput(header.operationType(), numbers, normalized);
    }

    private String normalize(String input) {
        if (input == null) {
            return "";
        }
        return input.trim();// 양쪽 공백 제거. 내부 공백은 유지. 빈 문자열도 허용. null은 빈 문자열로 처리.
    }
    // 구분자에 대한 정규식 생성. 기본 구분자는 ",|:". 커스텀 구분자가 있으면 해당 구분자를 regex로 변환. 특수문자도 처리.
    private List<Double> parseNumbers(ParsedHeader header) {
        String delimiterRegex = resolveDelimiterRegex(header.customDelimiter());
        return Arrays.stream(header.numberSection().split(delimiterRegex))
            .map(String::trim)
            .map(this::toNumber)
            .collect(Collectors.toList());
    }

    // 커스텀 구분자가 있으면 해당 구분자를 regex로 변환. 특수문자도 처리. 없으면 기본 구분자 regex 반환.
    private String resolveDelimiterRegex(String customDelimiter) {
        if (customDelimiter == null) {
            return defaultDelimiterRegex();
        }
        return Pattern.quote(customDelimiter);
    }

    // 입력 문자열에서 연산자, 커스텀 구분자, 숫자 섹션을 추출. "op=연산자|숫자섹션" 또는 "//구분자\n숫자섹션" 형식 지원. 없으면 기본 ADD 연산과 기본 구분자 사용.
    private ParsedHeader parseHeader(String input) {
        if (input.startsWith("op=")) {
            return parseOperatorHeader(input);
        }
        if (input.startsWith("//")) {
            int newLineIndex = input.indexOf("\n");
            String customDelimiter = input.substring(2, newLineIndex);
            String numberSection = input.substring(newLineIndex + 1);
            return new ParsedHeader(OperationType.ADD, customDelimiter, numberSection);
        }
        return new ParsedHeader(OperationType.ADD, null, input);
    }

    // "op=연산자|숫자섹션" 형식에서 연산자와 숫자 섹션을 추출. 연산자는 OperationType으로 변환. 숫자 섹션은 그대로 반환.
    private ParsedHeader parseOperatorHeader(String input) {
        int separatorIndex = input.indexOf('|');
        String operatorSymbol = input.substring(3, separatorIndex);
        String numberSection = input.substring(separatorIndex + 1);
        return new ParsedHeader(OperationType.fromString(operatorSymbol), null, numberSection);
    }

    // 기본 구분자 regex 반환. "," 또는 ":"로 구분.
    private String defaultDelimiterRegex() {
        return ",|:";
    }

    // 숫자 토큰을 double로 변환. 변환 실패 시 IllegalArgumentException 예외 발생.
    private double toNumber(String token) {
        try {
            return Double.parseDouble(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다");
        }
    }

    //  음수 검증. 숫자 리스트에 음수가 하나라도 있으면 IllegalArgumentException 예외 발생.
    private void validateNoNegative(List<Double> numbers) {
        boolean hasNegative = numbers.stream().anyMatch(number -> number < 0);
        if (hasNegative) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다");
        }
    }

    // 파싱 결과를 담는 클래스. 연산자, 숫자 리스트, 원본 입력을 포함.
    public static class ParsedInput {
        private final OperationType operationType;
        private final List<Double> numbers;
        private final String originalInput;

        // 생성자와 getter 메서드. 불변 객체로 설계.
        public ParsedInput(OperationType operationType, List<Double> numbers, String originalInput) {
            this.operationType = operationType;
            this.numbers = numbers;
            this.originalInput = originalInput;
        }

        public OperationType operationType() {
            return operationType;
        }

        public List<Double> numbers() {
            return numbers;
        }

        public String originalInput() {
            return originalInput;
        }
    }

    // 파싱된 헤더 정보를 담는 클래스. 연산자, 커스텀 구분자, 숫자 섹션을 포함. 내부적으로만 사용.
    private static class ParsedHeader {
        private final OperationType operationType;
        private final String customDelimiter;
        private final String numberSection;

        // 생성자와 getter 메서드. 불변 객체로 설계.
        private ParsedHeader(OperationType operationType, String customDelimiter, String numberSection) {
            this.operationType = operationType;
            this.customDelimiter = customDelimiter;
            this.numberSection = numberSection;
        }

        private OperationType operationType() {
            return operationType;
        }

        private String customDelimiter() {
            return customDelimiter;
        }

        private String numberSection() {
            return numberSection;
        }
    }
}

