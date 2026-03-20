package calculator;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/**
 * 힌트: 입력 문자열 파싱을 담당하는 클래스.
 * 구분자 추출, 숫자 토큰 분리, 연산자 추출 등을 여기서 처리할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class InputParser {
    private static final String DEFAULT_DELIMITER = ",|:"; // 쉼표 또는 콜론으로 구분

    public List<Double> parseNumbers(String input) { //
        String target = extractContent(input);
        String delimiter = extractDelimiter(input);

        return Arrays.stream(target.split(delimiter))
                .filter(s -> !s.isBlank())
                .map(this::convertToDouble)
                .toList();
    }

    public OperationType parseOperator(String input) {
        if (input != null && input.startsWith("op=")) {
            return OperationType.fromSymbol(input.substring(3, 4));
        }
        return OperationType.ADD;
    }

    private String extractDelimiter(String input) {
        if (input != null && input.startsWith("//")) {
            return Pattern.quote(input.substring(2, input.indexOf("\n")));
        }
        return DEFAULT_DELIMITER;
    }

    private String extractContent(String input) {
        if (input == null || input.isBlank()) return "0";
        if (input.startsWith("//")) return input.substring(input.indexOf("\n") + 1);
        if (input.startsWith("op=")) return input.substring(input.indexOf("|") + 1);
        return input;
    }

    private double convertToDouble(String token) {
        try {
            double value = Double.parseDouble(token.trim());
            if (value < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
        }
    }
}
