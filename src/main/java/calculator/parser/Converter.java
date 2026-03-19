package calculator.parser;

public interface Converter<S, T> {
    /**
     * 1. 입력값이 유효한지 식별 (Identify Input)
     * 2. 출력값이 목표하는 규격에 맞는지 식별 (Identify Output Context)
     * 3. 실제 변환 수행 (Transform)
     */
    T convert(S source);
}