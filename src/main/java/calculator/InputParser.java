package calculator;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputParser {

    //패턴 추가하면서 개발하기
     private static final Pattern Custom_Delimiter= Pattern.compile("^//(.)\n(.*)");
     private static final Pattern Op_Delimiter = Pattern.compile("^op=(.)\\|(.*)");

     //음수 허용을 하지 않으면 연산자에서 형식이 안 맞아서 튕겨남
     private static final Pattern Basic_Delimiter = Pattern.compile("^[-0-9]+([,:][-0-9]+)*$");

     //연산자 추출메서드 ( 커스텀 검사 -> op 검사 -> 기본 검사 순)
     public OperationType extractOp(String input) {

         Matcher matcher = Custom_Delimiter.matcher(input);
         if (matcher.matches()) {
             return OperationType.Plus;
         }

         Matcher matcherOp = Op_Delimiter.matcher(input);
         if(matcherOp.matches()){
             String op = matcherOp.group(1);
             return OperationType.fromDelimiter(op);
         }

         Matcher matcherBasic = Basic_Delimiter.matcher(input);
         if (matcherBasic.matches()){
             return OperationType.Plus;
         }

         throw new IllegalArgumentException("지원하지 않는 연산자입니다");
     }

     // 숫자만 추출
    public double[] extractNum(String input) {

        Matcher matcher = Custom_Delimiter.matcher(input);
        if (matcher.matches()) {
            String delimiter = matcher.group(1); // 커스텀 구분자
            String numbers = matcher.group(2); // 숫자 부분

            return getArray(numbers, delimiter);
        }

        Matcher matcherOp = Op_Delimiter.matcher(input);
        if (matcherOp.matches()){
            String numbers = matcherOp.group(2);

            return getArray(numbers);
        }

        Matcher matcherBasic = Basic_Delimiter.matcher(input);
        if (matcherBasic.matches()){
            return getDoubles(input);
        }

        throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다");
    }

    private double[] getDoubles(String input) {
        return Arrays.stream(input.split("[,:]"))
                .mapToDouble(token -> this.validateCheck(token))
                .toArray();
    }

    private double[] getArray(String numbers) {
        return Arrays.stream(numbers.split(","))
                .mapToDouble(token -> this.validateCheck(token))
                .toArray();
    }

    private double[] getArray(String numbersPart, String delimiter) {
        return Arrays.stream(numbersPart.split(Pattern.quote(delimiter)))
                .mapToDouble(token -> this.validateCheck(token))
                .toArray();
    }

    // 변환할 때 value 하나씩 필터링
    private double validateCheck(String input){
        String trimInput = input.trim();

        if(!trimInput.matches("^-?[0-9]+(\\.[0-9]+)?$")){
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다");
        }

        double number = Double.parseDouble(trimInput);
        if(number < 0){
            throw new IllegalArgumentException("음수는 입력할 수 없습니다");
        }
        return number;
    }

}
