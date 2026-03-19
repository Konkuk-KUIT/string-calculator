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
    private static final Pattern OPERATOR_PATTERN = Pattern.compile("op=(.)\\|(.*)");

    public ParsedInput parse(String input) {
        if (isBlank(input)) {
            return new ParsedInput(List.of(0.0), OperationType.ADD);
        }

        Matcher operatorMatcher = OPERATOR_PATTERN.matcher(input);
        if (operatorMatcher.matches()) {
            return parseWithOperator(operatorMatcher);
        }

        Matcher customMatcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (customMatcher.matches()) {
            return parseWithCustomDelimiter(customMatcher);
        }

        return new ParsedInput(splitAndConvert(input, DEFAULT_DELIMITER), OperationType.ADD);
    }

    private boolean isBlank(String input) {
        return input == null || input.isBlank();
    }

    private ParsedInput parseWithOperator(Matcher matcher) {
        OperationType operationType = OperationType.from(matcher.group(1));
        List<Double> numbers = splitAndConvert(matcher.group(2), DEFAULT_DELIMITER);
        return new ParsedInput(numbers, operationType);
    }

    private ParsedInput parseWithCustomDelimiter(Matcher matcher) {
        String delimiter = Pattern.quote(matcher.group(1));
        List<Double> numbers = splitAndConvert(matcher.group(2), delimiter);
        return new ParsedInput(numbers, OperationType.ADD);
    }

    private List<Double> splitAndConvert(String input, String delimiter) {
        return Arrays.stream(input.split(delimiter))
                .map(this::toDouble)
                .collect(Collectors.toList());
    }

    private double toDouble(String token) {
        try {
            double value = Double.parseDouble(token.trim());
            if (value < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + token);
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }
    }
}
