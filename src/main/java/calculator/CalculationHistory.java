package calculator;

import java.util.*;

/**
 * 힌트: 연산 이력을 관리하는 클래스.
 * 일급 컬렉션으로 구현해볼 것.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class CalculationHistory {

    private static final int HISTORY_LIMIT = 10;                    // 최대 저장 개수
    private final Deque<String> historyList = new ArrayDeque<>();   // 이력 저장용 데크

    public void addHistory(String input) {
        historyList.addFirst(input);
        if (historyList.size() > HISTORY_LIMIT) {
            historyList.removeLast();
        }
    }

    public List<String> getHistory() {
        return historyList.stream().toList();
    }
}
