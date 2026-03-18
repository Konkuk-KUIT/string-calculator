package calculator;

import java.util.List;

// 입력 문자열의 파싱 결과를 담아 전달하는 데이터 객체(DTO)
public record ParsedData(
        OperationType operationType,
        List<Double> numbers
) {
}
