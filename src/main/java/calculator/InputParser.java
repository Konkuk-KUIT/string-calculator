package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/**
 * 힌트: 입력 문자열 파싱을 담당하는 클래스.
 * 구분자 추출, 숫자 토큰 분리, 연산자 추출 등을 여기서 처리할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class InputParser {
    public List<Integer> parse(String input){
        List<Integer> numbers = new ArrayList<>();

        // 1. null or 빈 문자열 처리
        if (input == null || input.isEmpty()){
            return numbers;
        }

        String[] tokens;
        if(input.startsWith("//")){
            String[] parts = input.split("\n");

            String delimiter = parts[0].substring(2);
            String numbersParts = parts[1];

            tokens = numbersParts.split(Pattern.quote(delimiter));
        }else {
            // 기본 구분자
            tokens = input.split(",|:");
        }
        // 3. 숫자로 변환
        for (String token : tokens){
            if (token.trim().isEmpty()){
                throw new IllegalArgumentException("지원하지 않는 연산자입니다");
            }
            try{
                int num = Integer.parseInt(token.trim());
                validateNumber(num);
                numbers.add(num);
            } catch (NumberFormatException e){
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다. " + token);
            }
        }

        return numbers;
    }
    private void validateNumber(int number){
        if(number<0){
            throw new IllegalArgumentException("음수는 입력할 수 없습니다." + number);
        }
    }
}

