package calculator;

import java.util.List;



/**
 * 진입점. 흐름 조율만 담당한다.
 * 파싱, 계산, 이력 관리를 직접 구현하지 말 것.
 * 각 책임은 별도 클래스에 위임할 것.
 */
public class StringCalculator {
    private final InputParser parser = new InputParser();
    private final CalculationHistory history = new CalculationHistory();

    public double calculate(String input) {
        history.add(input);


        //1. null or 빈 문자열
        if (input == null || input.isEmpty()) {
            return 0;
        }
        if (input.startsWith("op=")) {
            String[] parts = input.split("\\|");

            char op = parts[0].charAt(3);
            String numbersPart = parts[1];

            List<Integer> numbers = parser.parse(numbersPart);

            OperationType operation = OperationType.from(op);
            double result = operation.apply(numbers);


            return result;
        }

        // 2. 파싱
        List<Integer> numbers = parser.parse(input);

        //3. 덧셈
        double sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
    public List<String> getHistory(){
        return history.getAll();
    }

}
