package calculator;

import java.util.List;

/**
 * 힌트: 연산자 종류를 나타내는 enum.
 * +, -, *, / 를 표현하고, 각 연산자에 맞는 계산을 수행할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public enum OperationType {
    ADD {
        public double calculate(List<Double> numbers) {
            return numbers.stream().reduce(0.0, Double::sum);
        }
    },

    SUBTRACT {
        public double calculate(List<Double> numbers) {
            return numbers.stream()
                    .skip(1)
                    .reduce(numbers.get(0),(a,b)->a-b);
        }
    },

    MULTIPLY {
        public double calculate(List<Double> numbers) {
            return numbers.stream()
                    .reduce(1.0,(a,b)->a*b);
        }
    },

    DIVIDE {
        public double calculate(List<Double> numbers) {

            return numbers.stream()
                    .skip(1)
                    .reduce(numbers.get(0),(a,b)->{
                        if(b==0) throw new IllegalArgumentException("0으로 나눌 수 없습니다");
                        return Math.round((double) a / b * 10) / 10.0;
                    });
        }
    };

    public abstract double calculate(List<Double> numbers);

    public static OperationType from(String symbol){

        return switch(symbol){
            case "+" -> ADD;
            case "-" -> SUBTRACT;
            case "*" -> MULTIPLY;
            case "/" -> DIVIDE;
            default -> throw new IllegalArgumentException("지원하지 않는 연산자입니다");
        };
    }
}
