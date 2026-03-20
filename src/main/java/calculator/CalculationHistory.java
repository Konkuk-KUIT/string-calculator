package calculator;

import java.util.ArrayDeque;
import java.util.List;

/**
 * 힌트: 연산 이력을 관리하는 클래스.
 * 일급 컬렉션으로 구현해볼 것.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class CalculationHistory {
    private static final int MAX_HISTORY = 10;

    private final ArrayDeque<String> historyList = new ArrayDeque<>();

    //계산 결과 저장
    public void addHistory(String history) {
        historyList.addFirst(history);

        if (historyList.size() > MAX_HISTORY) {
            historyList.removeLast();
        }
    }

    /**
     * 최근 계산 이력을 반환한다.
     */
    public List<String> getRecentHistory() {
        return historyList.stream().toList();
    }

}
