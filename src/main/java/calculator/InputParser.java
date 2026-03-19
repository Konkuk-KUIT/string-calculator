package calculator;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 힌트: 입력 문자열 파싱을 담당하는 클래스.
 * 구분자 추출, 숫자 토큰 분리, 연산자 추출 등을 여기서 처리할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class InputParser {
    private static final String DEFAULT_DELIMITER = ",|:";

    public OperationType parseOperator(String input) {
        if (input.startsWith("op=")) {
            return OperationType.from(input.substring(3, 4));
        }
        return OperationType.PLUS;
    }

    public double[] parseNumbers(String input) {
        String content = input;

        if (input.startsWith("op=")) {
            int pipeIndex = input.indexOf("|");
            content = input.substring(pipeIndex + 1);
        }

        String delimiter = DEFAULT_DELIMITER;

        Matcher m = Pattern.compile("//(.)\n(.*)").matcher(content);
        if (m.find()) {
            delimiter += "|" + Pattern.quote(m.group(1));
            content = m.group(2);
        }
        return convertToDoubles(content.split(delimiter));
    }

    private double[] convertToDoubles(String[] tokens) {
        return Arrays.stream(tokens)
                .filter(s -> !s.isBlank())
                .mapToDouble(this::validateAndParse)
                .toArray();
    }

    private double validateAndParse(String s) {
        try {
            double n = Double.parseDouble(s);
            if (n < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
        }
    }
}
