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
        return input.trim();
    }

    private List<Double> parseNumbers(ParsedHeader header) {
        String delimiterRegex = resolveDelimiterRegex(header.customDelimiter());
        return Arrays.stream(header.numberSection().split(delimiterRegex))
            .map(String::trim)
            .map(this::toNumber)
            .collect(Collectors.toList());
    }

    private String resolveDelimiterRegex(String customDelimiter) {
        if (customDelimiter == null) {
            return defaultDelimiterRegex();
        }
        return Pattern.quote(customDelimiter);
    }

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

    private ParsedHeader parseOperatorHeader(String input) {
        int separatorIndex = input.indexOf('|');
        String operatorSymbol = input.substring(3, separatorIndex);
        String numberSection = input.substring(separatorIndex + 1);
        return new ParsedHeader(OperationType.fromString(operatorSymbol), null, numberSection);
    }

    private String defaultDelimiterRegex() {
        return ",|:";
    }

    private double toNumber(String token) {
        try {
            return Double.parseDouble(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다");
        }
    }

    private void validateNoNegative(List<Double> numbers) {
        boolean hasNegative = numbers.stream().anyMatch(number -> number < 0);
        if (hasNegative) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다");
        }
    }

    public static class ParsedInput {
        private final OperationType operationType;
        private final List<Double> numbers;
        private final String originalInput;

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

    private static class ParsedHeader {
        private final OperationType operationType;
        private final String customDelimiter;
        private final String numberSection;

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

