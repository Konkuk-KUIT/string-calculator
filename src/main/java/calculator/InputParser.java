package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.List;
import java.util.Arrays;

/**
 * 힌트: 입력 문자열 파싱을 담당하는 클래스.
 * 구분자 추출, 숫자 토큰 분리, 연산자 추출 등을 여기서 처리할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class InputParser {
    private static final String DELIMITERS = ",|:";
    private static final Pattern DELIMITER_PATTERN = Pattern.compile("^//(.*)\n(.*)");

    //문자열에서 연산자 추출
    public OperationType parseOperationType(String input) {
        if (input == null || input.trim().isEmpty()) {
            return OperationType.ADD;
        }

        if (!input.startsWith("op=")) {
            return OperationType.ADD;
        }

        int separatorIndex = input.indexOf("|");
        if (separatorIndex < 0) {
            throw new IllegalArgumentException("연산자 형식이 올바르지 않습니다.");
        }

        String operatorSymbol = input.substring(3, separatorIndex);
        return OperationType.symbolToEnum(operatorSymbol);
    }

    //문자열에서 숫자 추출
    public List<Double> parseNumbers(String input) {
        if (input == null || input.trim().isEmpty()) {
            return List.of();
        }

        String dataPart = parseMoreNumbers(input);
        String delimiters = DELIMITERS;
        String numbersPart = dataPart;

        Matcher matcher = DELIMITER_PATTERN.matcher(dataPart);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1);

            if (customDelimiter.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
            }

            delimiters = DELIMITERS + "|" + Pattern.quote(customDelimiter);
            numbersPart = matcher.group(2);
        }

        if (numbersPart.isBlank()) {
            return List.of();
        }

        return Arrays.stream(numbersPart.split(delimiters))
                .map(String::trim)
                .map(this::parseAndValidateNumber)
                .toList();
    }

    //op= 형식일 경우 숫자 추출
    private String parseMoreNumbers(String input) {
        if (!input.startsWith("op=")) {
            return input;
        }

        int separatorIndex = input.indexOf("|");
        if (separatorIndex < 0) {
            throw new IllegalArgumentException("연산자 형식이 올바르지 않습니다.");
        }

        return input.substring(separatorIndex + 1);
    }

    //숫자 아닌 값, 음수 예외처리
    private double parseAndValidateNumber(String text) {
        try {
            double number = Double.parseDouble(text);

            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }

            return number;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
        }
    }
}
