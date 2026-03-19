package calculator.parser;

import calculator.domain.Operand;

import java.util.List;
import java.util.stream.Collectors;

/**
 * String 리스트를 받아서 내부 검증을 거친 후 Double 리스트로 변환하는 클래스
 */
public class StrToOperandConverter implements Converter<List<String>, List<Double>> {

    @Override
    public List<Double> convert(List<String> tokens) {
        // 1. 입력값 식별: 비어있거나 null인지 확인 (필요시 추가)
        // 2. 출력값 식별: List<Double> 형태로의 변환 목표 확인
        // 3. 변환 수행: Operand 객체를 경유하여 안전하게 변환
        return tokens.stream()
                .map(Operand::new) // 여기서 입력 식별 및 검증이 동시에 일어남
                .map(Operand::getValue) // 최종 출력값(Double) 추출
                .collect(Collectors.toList());
    }
}