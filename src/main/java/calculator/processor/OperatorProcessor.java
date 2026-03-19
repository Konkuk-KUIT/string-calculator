package calculator.processor;

import calculator.domain.OperationType;

//연산자는 추출 결과가 OperationType이어야 하므로 이를 명시
public interface OperatorProcessor extends Extractor<OperationType>, Stripper {
}
