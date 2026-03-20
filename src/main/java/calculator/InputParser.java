package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/**
 * 힌트: 입력 문자열 파싱을 담당하는 클래스.
 * 구분자 추출, 숫자 토큰 분리, 연산자 추출 등을 여기서 처리할 수 있다.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class InputParser {

	private static final String DEFAULT_DELIMITER_REGEX = ",|:";

	public ParsedInput parse(String input) {
		OperationType operation = extractOperation(input);
		String expression = stripOperationPrefix(input);
		String delimiterRegex = extractDelimiterRegex(expression);
		String body = stripCustomDelimiterPrefix(expression);
		List<Double> numbers = parseNumbers(body, delimiterRegex);
		return new ParsedInput(operation, numbers);
	}

	private OperationType extractOperation(String input) {
		if (input == null || !input.startsWith("op=")) {
			return OperationType.ADD;
		}
		validateOperationFormat(input);
		return OperationType.fromSymbol(input.charAt(3));
	}

	private String stripOperationPrefix(String input) {
		if (input == null || !input.startsWith("op=")) {
			return input;
		}
		validateOperationFormat(input);
		return input.substring(5);
	}

	private void validateOperationFormat(String input) {
		if (input.length() < 6 || input.charAt(4) != '|') {
			throw new IllegalArgumentException("지원하지 않는 연산자입니다");
		}
	}

	private String extractDelimiterRegex(String expression) {
		if (expression == null || !expression.startsWith("//")) {
			return DEFAULT_DELIMITER_REGEX;
		}
		int newLineIndex = expression.indexOf("\n");
		if (newLineIndex < 0) {
			throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다");
		}
		String customDelimiter = expression.substring(2, newLineIndex);
		return Pattern.quote(customDelimiter);
	}

	private String stripCustomDelimiterPrefix(String expression) {
		if (expression == null || !expression.startsWith("//")) {
			return expression;
		}
		int newLineIndex = expression.indexOf("\n");
		if (newLineIndex < 0) {
			throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다");
		}
		return expression.substring(newLineIndex + 1);
	}

	private List<Double> parseNumbers(String body, String delimiterRegex) {
		if (body == null || body.isBlank()) {
			return List.of();
		}
		return Arrays.stream(body.split(delimiterRegex))
			.map(String::trim)
			.map(this::toNumber)
			.toList();
	}

	private double toNumber(String token) {
		try {
			double value = Double.parseDouble(token);
			validateNegative(value);
			return value;
		} catch (NumberFormatException exception) {
			throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다");
		}
	}

	private void validateNegative(double value) {
		if (value < 0) {
			throw new IllegalArgumentException("음수는 입력할 수 없습니다");
		}
	}

	public record ParsedInput(OperationType operationType, List<Double> numbers) {
	}
}
