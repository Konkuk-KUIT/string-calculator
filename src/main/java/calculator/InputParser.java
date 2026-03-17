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
    public ParsedInput parse(String input){

        OperationType op = extractOperation(input);

        String numbersPart = extractNumbers(input);

        String delimiter = extractDelimiter(input);

        List<Double> numbers = Arrays.stream(numbersPart.split(delimiter))
                .map(s -> {
                    try {
                        return Double.parseDouble(s);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다");
                    }
                })
                .peek(n -> {
                    if(n < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다");
                })
                .collect(Collectors.toList());

        return new ParsedInput(op,numbers);
    }

    private OperationType extractOperation(String input){

        if(!input.startsWith("op="))
            return OperationType.ADD;

        String symbol = input.substring(3,4);

        return OperationType.from(symbol);
    }

    private String extractNumbers(String input){

        if(input.startsWith("op="))
            return input.substring(input.indexOf("|")+1);

        if(input.startsWith("//"))
            return input.substring(input.indexOf("\n")+1);

        return input;
    }

    private String extractDelimiter(String input){

        if(input.startsWith("//"))
            return Pattern.quote(input.substring(2,3));

        return "[,:]";
    }
}
