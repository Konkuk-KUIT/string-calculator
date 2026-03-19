package calculator.processor;

// T는 추출될 결과의 타입 (연산자면 OperationType, 구분자면 String 등)
public interface Extractor<T> {
    T extract(String input);
}