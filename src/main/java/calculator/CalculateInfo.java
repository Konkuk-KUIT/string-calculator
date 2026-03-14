package calculator;

import java.util.List;
import java.util.stream.Collectors;

public class CalculateInfo {
    OperationType operator;
    List<Double> inputs;

    public CalculateInfo(List<Double> inputs) {
        this.inputs = inputs.stream().map(input -> {
            if(input < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            return input;
        }).collect(Collectors.toList());
        this.operator = OperationType.ADD;
    }

    public CalculateInfo() {
        this.inputs = List.of(0.0);
        this.operator = OperationType.ADD;
    }

    public CalculateInfo(List<Double> inputs, OperationType operator) {
        this.inputs = inputs.stream().map(input -> {
            if(input < 0) throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            return input;
        }).collect(Collectors.toList());
        this.operator = operator;
    }

    public double calculate() {
        if(operator == OperationType.ADD) return add();
        if(operator == OperationType.SUBTRACT) return subtract();
        if(operator == OperationType.MULTIPLY) return multiply();
        if(operator == OperationType.DIVIDE) return divide();
        throw new IllegalArgumentException("유효하지 않은 연산자입니다.");
    }

    public double add() {
        return inputs.stream().reduce(Double::sum).orElse(0.0);
    }

    public double subtract() {
        return inputs.stream().reduce((a, b) -> a - b).orElse(0.0);
    }

    public double multiply() {
        return inputs.stream().reduce((a, b) -> a * b).orElse(0.0);
    }

    public double divide() {
        return inputs.stream().reduce((a, b) -> {
            if(b == 0) throw new IllegalArgumentException("0으로 나눌 수 없습니다.");
            return Math.round(((a / b) * 10.0)) / 10.0;
        }).orElse(0.0);
    }
}
