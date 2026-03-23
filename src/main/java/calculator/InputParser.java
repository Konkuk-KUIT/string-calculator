package calculator;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 힌트: 입력 문자열 파싱을 담당하는 클래스.
 * 구분자 추출, 숫자 토큰 분리, 연산자 추출 등을 여기서 처리할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class InputParser {
    private static final String OP_PREFIX = "op=";
    private static final String CUSTOM_DELIM_PREFIX = "//";

    public ParsedInput parse(String input) {
        if(input == null || input.isBlank()) {
            return new ParsedInput(OperationType.PLUS, new Numbers(Collections.emptyList()));
        }
        String remaining = input;
        OperationType op = extractOperation(remaining);
        remaining = removePrefix(remaining, OP_PREFIX, 5);

        String delimiter = extractDelimiter(remaining);
        remaining = removePrefix(remaining, CUSTOM_DELIM_PREFIX, 4);

        return new ParsedInput(op, new Numbers(extractNumbers(remaining, delimiter)));
    }

    private List<Double> extractNumbers(String text, String delimiterRegex) {
        if (text.isEmpty()) return Collections.emptyList();

        // 1. split으로 글자를 쪼개서 컨베이어 벨트(스트림)에 올림
        return Arrays.stream(text.split(delimiterRegex))
                // 2. 글자("1")를 진짜 실수(1.0)로 변환하는 기계(parseNumber) 통과시킴
                .map(this::parseNumber)
                // 3. 변환된 숫자들을 리스트 바구니에 쓸어 담음
                .collect(Collectors.toList());
    }

    private String extractDelimiter(String text) {
        if (text.startsWith(CUSTOM_DELIM_PREFIX)) {
            // "//;\n" 에서 딱 2번째 인덱스인 ';' 글자 하나만 찝어냄.
            // Pattern.quote는 ';'를 정규식 에러 안 나게 안전하게 포장하는 역할.
            return Pattern.quote(text.substring(2, 3));
        }
        return ",|:";
    }

    private String removePrefix(String text, String prefix, int lengthToRemove) {
        if (text.startsWith(prefix)) {
            // 앞에서부터 lengthToRemove 만큼 건너뛰고, 그 뒤부터 끝까지만 남겨라!
            return text.substring(lengthToRemove);
        }
        return text;
    }

    private double parseNumber(String token) {
        try {
            double number = Double.parseDouble(token); // 글자를 숫자로 변환 시도
            validatePositive(number); // 음수인지 검사소로 보냄
            return number;
        } catch (NumberFormatException e) {
            // "a", "안녕" 같은 걸 숫자로 바꾸려다 실패하면 여기서 에러 발생
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
        }
    }

    private void validatePositive(double number) {
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
        }
    }

    private OperationType extractOperation(String text) {
        if (text.startsWith(OP_PREFIX)) {
            // "op=+" 에서 딱 3번째 인덱스인 '+' 글자 하나만 찝어서 from 메서드에 넘깁니다.
            return OperationType.from(text.substring(3, 4));
        }
        return OperationType.PLUS;
    }

}
