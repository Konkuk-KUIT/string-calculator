package calculator.processor;

import calculator.domain.OperationType;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DefaultOperatorProcessor implements OperatorProcessor {
    // op= 다음에 [+, -, *, /] 중 하나가 오고 그 뒤에 "|"가 오는 패턴
    private static final Pattern OPERATOR_PATTERN = Pattern.compile("op=(.)\\|");

    @Override
    public OperationType extract(String input) {
        if (input == null || input.isBlank()) {
            return OperationType.PLUS;
        }

        Matcher matcher = OPERATOR_PATTERN.matcher(input);
        if (matcher.find()) {
            return OperationType.fromSymbol(matcher.group(1));
        }

        return OperationType.PLUS;
    }

    @Override
    public String strip(String input) {
        if (input == null || input.isBlank()) {
            return "";
        }

        Matcher matcher = OPERATOR_PATTERN.matcher(input);
        return matcher.replaceFirst("");
    }
}