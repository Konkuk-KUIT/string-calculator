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
    private static final Pattern CUSTOM_PATTERN = Pattern.compile("^//(.*)\n(.*)");
    private static final String DEFAULT_DELIMITERS = ",|:";

    // 주어진 input 원본 문자열을 계산에 필요한 DTO로 변환
    public ParsedData parseInput(String input) {
        OperationType operationType = extractOperation(input);  // input 문자열로부터, 연산자 추출
        String dataPart = extractDataPart(input);               // input 문자열로부터 숫자 및 구분자 파트 추출

        return new ParsedData(operationType, parseNumsAndDelimiters(dataPart));
    }

    // 주어진 input 문자열에서 연산자(+,-,*,/)를 추출하는 함수
    private OperationType extractOperation(String input) {
        if (input.startsWith("op=")) {
            int splitIndex = input.indexOf('|');
            return OperationType.fromSymbol(input.substring(3, splitIndex));
        }
        return OperationType.ADD;  // 연산자가 지정되지 않은 경우, 기본 연산자(+) 사용
    }

    // 주어진 input 문자열에서 숫자 및 구분자를 추출하는 함수
    private String extractDataPart(String input) {
        if (input.startsWith("op=")) {
            int splitIndex = input.indexOf('|');
            return input.substring(splitIndex + 1);
        }
        return input;
    }

    // 문자열에서 숫자 및 구분자를 구분하는 함수
    private List<Double> parseNumsAndDelimiters(String dataPart) {
        Matcher matcher = CUSTOM_PATTERN.matcher(dataPart);
        String delimiters = DEFAULT_DELIMITERS; // ",|:" 가 delimiters 에 저장된다
        String numbersPart = dataPart;

        if (matcher.find()) {
            delimiters = Pattern.quote(matcher.group(1));
            numbersPart = matcher.group(2);
        }
        return parseNumbers(numbersPart, delimiters);
    }

    // 문자열에서 주어진 구분자를 기준으로 숫자만 추출하는 함수
    private List<Double> parseNumbers(String numbersPart, String delimiters) {
        if (numbersPart.isEmpty()) {
            return List.of(0.0);
        }
        return Arrays.stream(numbersPart.split(delimiters))
                .map(String::trim)
                .map(this::parseAndValidateNumber)
                .toList();
    }

    // 문자열에서 숫자를 추출하는 과정에서, 음수 값 확인하는 함수
    private double parseAndValidateNumber(String numberString) {
        try {
            double number = Double.parseDouble(numberString);
            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
        }
    }

}
