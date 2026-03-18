package calculator;

import java.util.ArrayList;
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
    private static final int FIRST = 1;
    private static final int SECOND = 2;

    public CalculateInfo checkNumber(String input) {
        if(input == null || input.isEmpty()) return new CalculateInfo();
        if(input.length() == 1) return new CalculateInfo(List.of(Double.parseDouble(input)));
        if(input.contains("\\n")) input = input.replace("\\n","\n"); // \n을 치면 개행 문자로 인식하게끔 하였다.
        if(input.contains("//") && input.contains("\n")) return patternMatch(input);
        if(input.contains("op=") && (input.contains(",") || input.contains(":"))) return splitOperatorNumber(input);
        if(input.contains(",") || input.contains(":")) return splitNumber(input);
        throw new IllegalArgumentException("지원하지 않는 연산자입니다.");
    }

    private CalculateInfo splitOperatorNumber(String input) {
        List<String> inputs = Arrays.stream(input.split("[|=]")).toList();
        OperationType operator = OperationType.selectOperator(inputs.get(FIRST));
        return splitNumber(inputs.get(SECOND), operator);
    }

    private CalculateInfo patternMatch(String input) {
        Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(input);
        List<String> inputs;
        if(matcher.find()) {
            String customDelimiter = matcher.group(FIRST);
            inputs = Arrays.stream(matcher.group(SECOND).split(Pattern.quote(customDelimiter))).toList();
            return parseNumber(inputs);
        }
        return parseNumber(new ArrayList<>());
    }

    private CalculateInfo splitNumber(String input) {
        List<String> inputs = Arrays.stream(input.split("[,:]")).toList();
        return parseNumber(inputs);
    }

    private CalculateInfo parseNumber(List<String> inputs) {
        try {
            List<Double> DoubleInputs = inputs.stream().map(Double::parseDouble).toList();
            return new CalculateInfo(DoubleInputs);
        } catch (NumberFormatException e) { throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다."); }
    }

    private CalculateInfo splitNumber(String input, OperationType operator) {
        List<String> inputs = Arrays.stream(input.split("[,:]")).toList();
        return parseNumber(inputs, operator);
    }

    private CalculateInfo parseNumber(List<String> inputs, OperationType operator) {
        try {
            List<Double> DoubleInputs = inputs.stream().map(Double::parseDouble).toList();
            return new CalculateInfo(DoubleInputs, operator);
        } catch (Exception e) { throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다."); }
    }
}
