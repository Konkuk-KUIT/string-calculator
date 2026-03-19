package calculator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 힌트: 연산 이력을 관리하는 클래스.
 * 일급 컬렉션으로 구현해볼 것.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class CalculationHistory {
    private static final int MAX_HISTORY_SIZE = 10;

    private final LinkedList<String> history = new LinkedList<>();

    public void add(String input, double result) {
        if (history.size() >= MAX_HISTORY_SIZE) {
            history.removeFirst();
        }
        history.add(String.format("입력: %s => 결과: %.1f", input, result));
    }

    public List<String> findAll() {
        List<String> reversedList = new ArrayList<>(history);
        Collections.reverse(reversedList);

        return Collections.unmodifiableList(reversedList);
    }
}
