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
    private static final String DEFAULT_DELIMITERS = ",|:";
    private static final Pattern OPERATOR_PATTERN = Pattern.compile("op=(.)\\|(.*)");
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\\n(.*)");

    // 문자열에서 연산자 기호 추출
    public String parseOperator(String input) {
        if (input == null || input.isBlank()) return "+";

        Matcher matcher = OPERATOR_PATTERN.matcher(input);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return "+"; // 지정되지 않은 경우 기본값
    }

    // 문자열에서 리스트 추출 후 검증
    public List<Double> parseNumbers(String input) {
        if (input == null || input.isBlank()) return List.of();

        String target = extractTargetContent(input);
        String delimiter = extractDelimiter(input);

        return Arrays.stream(target.split(delimiter))
                .filter(s -> !s.isBlank())
                .map(this::convertToDouble)
                .collect(Collectors.toList());
    }

    private String extractTargetContent(String input) {
        String result = input;
        Matcher opMatcher = OPERATOR_PATTERN.matcher(result);
        if (opMatcher.find()) result = opMatcher.group(2);

        Matcher customMatcher = CUSTOM_DELIMITER_PATTERN.matcher(result);
        if (customMatcher.find()) result = customMatcher.group(2);

        return result;
    }

    private String extractDelimiter(String input) {
        Matcher customMatcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if (customMatcher.find()) {
            return Pattern.quote(customMatcher.group(1));
        }
        return DEFAULT_DELIMITERS;
    }

    private double convertToDouble(String s) {
        try {
            double value = Double.parseDouble(s.trim());
            if (value < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + value);
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + s);
        }
    }
}