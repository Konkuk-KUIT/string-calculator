package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.function.DoubleBinaryOperator;

/**
 * 힌트: 연산자 종류를 나타내는 enum.
 * +, -, *, / 를 표현하고, 각 연산자에 맞는 계산을 수행할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public enum OperationType {
	ADD('+', (left, right) -> left + right),
	SUBTRACT('-', (left, right) -> left - right),
	MULTIPLY('*', (left, right) -> left * right),
	DIVIDE('/', (left, right) -> divide(left, right));

	private final char symbol;
	private final DoubleBinaryOperator operator;

	OperationType(char symbol, DoubleBinaryOperator operator) {
		this.symbol = symbol;
		this.operator = operator;
	}

	public static OperationType fromSymbol(char symbol) {
		return Arrays.stream(values())
			.filter(type -> type.symbol == symbol)
			.findFirst()
			.orElseThrow(() -> new IllegalArgumentException("지원하지 않는 연산자입니다"));
	}

	public double calculate(List<Double> numbers) {
		if (numbers.isEmpty()) {
			return 0;
		}
		return numbers.stream()
			.skip(1)
			.reduce(numbers.get(0), operator::applyAsDouble);
	}

	private static double divide(double left, double right) {
		if (right == 0) {
			throw new IllegalArgumentException("0으로 나눌 수 없습니다");
		}
		return left / right;
	}
}
