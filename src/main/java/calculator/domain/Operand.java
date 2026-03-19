package calculator.domain;

public class Operand {
    private final double value;

    public Operand(String s) {
        double parsedValue = parse(s);
        validate(parsedValue);
        this.value = parsedValue;
    }

    private double parse(String s) {
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + s);
        }
    }

    private void validate(double value) {
        if (value < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + value);
        }
    }

    public double getValue() {
        return value;
    }
}
