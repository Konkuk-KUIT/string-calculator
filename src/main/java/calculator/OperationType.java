package calculator;

import java.util.List;

/**
 * 힌트: 연산자 종류를 나타내는 enum.
 * +, -, *, / 를 표현하고, 각 연산자에 맞는 계산을 수행할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public enum OperationType {

    ADD('+'){
        public double apply(List<Integer> numbers){
            int result =0;
            for(int n: numbers) result +=n;
            return result;
        }
    },
    SUB('-'){
        public double apply(List<Integer> numbers){
            int result = numbers.get(0);
            for (int i=1; i<numbers.size(); i++){
                result -=numbers.get(i);
            }
            return result;
        }
    },
    MUL('*'){
        public double apply(List<Integer>numbers){
            int result =1;
            for (int n: numbers) result *=n;
            return result;
        }
    },
    DIV('/'){
        public double apply(List<Integer>numbers){
            double result = numbers.get(0);
            for (int i=1; i<numbers.size(); i++){
                int n = numbers.get(i);
                if(n==0){
                    throw new IllegalArgumentException("0으로 나눌 수 없습니다.");
                }
                result /= n;
            }
            return Math.round(result*10) / 10.0;
        }

    };
    private final char symbol;

    OperationType(char symbol){
        this.symbol = symbol;
    }
    public abstract double apply(List<Integer>numbers);

    public static OperationType from(char op){
        for(OperationType type : values()){
            if (type.symbol == op) return type;
        }
        throw new IllegalArgumentException("지원하지 않는 연산자입니다");
    }

}
