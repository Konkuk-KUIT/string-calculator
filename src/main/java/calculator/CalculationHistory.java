package calculator;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 힌트: 연산 이력을 관리하는 클래스.
 * 일급 컬렉션으로 구현해볼 것.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class CalculationHistory {
    private static final int MAX_SIZE = 10;
    private final Deque<String> records = new ArrayDeque<>();

    public void add(String input, double result) {
        if (records.size() >= MAX_SIZE) {
            records.pollFirst();
        }
        records.addLast(formatRecord(input, result));
    }

    public List<String> getLatestFirst() {
        return records.stream()
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        list -> {
                            java.util.Collections.reverse(list);
                            return list;
                        }
                ));
    }

    public int size() {
        return records.size();
    }

    private String formatRecord(String input, double result) {
        return "입력: \"" + input + "\" → 결과: " + result;
    }
}
