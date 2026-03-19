package calculator.domain;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class CalculationHistory {
    private final Deque<String> logs = new ArrayDeque<>();

    public void save(String input, double result) {
        if (logs.size() >= 10) logs.removeLast();
        logs.addFirst(String.format("Input: %s, Result: %s", input, result));
    }

    public List<String> getRecentLogs() {
        return List.copyOf(logs);
    }
}
