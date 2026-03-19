package calculator;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ResultFormatter {
    public double format(double result) {
        return BigDecimal.valueOf(result)
                .setScale(1, RoundingMode.FLOOR)
                .doubleValue();
    }
}
