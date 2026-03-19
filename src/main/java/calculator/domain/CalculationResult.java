package calculator.domain;

public class CalculationResult {
    private final double value;

    public CalculationResult(double rawValue) {
        // 소수점 첫째 자리 보정 로직
        this.value = Math.round(rawValue * 10) / 10.0;
    }

    public double getValue() { return value; }
}
