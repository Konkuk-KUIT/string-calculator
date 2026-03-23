package calculator;

import java.util.List;

//숫자 목록 관리 및 계산 - 일급 컬렉션
public class Numbers {
    private final List<Double> values;

    public Numbers(List<Double> values) {
        this.values = values;
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    public boolean isSingle() {
        return values.size() == 1;
    }

    public double getFirst() {
        return values.get(0);
    }

    public double calculateWith(OperationType op) {
        return values.stream()
                .skip(1) // 첫 번째 숫자는 초기값이므로 스킵
                .reduce(values.get(0), op::apply); // 누적 계산 (람다 활용)
    }

}
