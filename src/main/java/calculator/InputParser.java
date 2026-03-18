package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 힌트: 입력 문자열 파싱을 담당하는 클래스.
 * 구분자 추출, 숫자 토큰 분리, 연산자 추출 등을 여기서 처리할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */

public class InputParser {
    private static final String DEFAULT_DELIMITER = "[,:]";
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\n(.*)");
    private static final Pattern OPERATOR_PATTERN = Pattern.compile("op=(.)\\.(.*)");

    // op=(.) → 연산자 한 글자, \| → 리터럴 |, (.*) → 나머지 숫자열
    private static final Pattern OP_PREFIX = Pattern.compile("op=(.)\\|(.*)");

    public ParsedInput parse(String input) {
        if (input == null || input.isBlank()) {
            return new ParsedInput(OperationType.ADD, List.of());
        }

        Matcher opMatcher = OP_PREFIX.matcher(input);
        if (opMatcher.matches()) {
            return parseWithOperator(opMatcher);
        }

        Matcher customMatcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (customMatcher.matches()) {
            return parseWithCustomDelimiter(customMatcher);
        }

        return new ParsedInput(OperationType.ADD, extractNumbers(input, DEFAULT_DELIMITER));
    }

    private ParsedInput parseWithOperator(Matcher matcher) {
        OperationType operationType = OperationType.from(matcher.group(1));
        List<Double> numbers = extractNumbers(matcher.group(2), DEFAULT_DELIMITER);
        return new ParsedInput(operationType, numbers);
    }

    private ParsedInput parseWithCustomDelimiter(Matcher matcher) {
        String delimiter = Pattern.quote(matcher.group(1));
        List<Double> numbers = extractNumbers(matcher.group(2), delimiter);
        return new ParsedInput(OperationType.ADD, numbers);
    }

    private List<Double> extractNumbers(String numbersStr, String delimiter) {
        if (numbersStr.isBlank()) return List.of();
        return Arrays.stream(numbersStr.split(delimiter))
                .map(this::toValidatedNumber)
                .collect(Collectors.toList());
    }

    private double toValidatedNumber(String token) {
        try {
            double value = Double.parseDouble(token.trim());
            if (value < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + token);
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }
    }
}