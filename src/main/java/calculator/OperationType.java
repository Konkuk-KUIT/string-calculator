package calculator;

import java.util.Arrays;

public enum OperationType {
    Plus("+") {public double apply(double x , double y) {return x+y;} },
    Minus("-"){public double apply(double x, double y) {return x-y;} },
    Multiple("*"){public double apply(double x, double y) {return x*y;} },
    Divide("/"){public double apply(double x, double y) {
        if (y ==0 ){
            throw new IllegalArgumentException("0으로 나눌 수 없습니다");
        }
        double result = x/y;
        String format = String.format("%.1f", result);
        return Double.parseDouble(format);
        }
    };

    private final String delimiter;

    OperationType(String delimiter){
        this.delimiter = delimiter;
    }

    public abstract double apply(double x, double y);


    public static OperationType fromDelimiter(String delimiter) {
        return Arrays.stream(values())
                .filter(op -> op.delimiter.equals(delimiter))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("지원하지 않는 연산자입니다"));
    }

}
