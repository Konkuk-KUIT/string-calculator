package calculator;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * 힌트: 연산 이력을 관리하는 클래스.
 * 일급 컬렉션으로 구현해볼 것.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class CalculationHistory {
    private static final int MAX_SIZE = 10;
    private final LinkedList<String> history = new LinkedList<>(); // LinkedList 를 사용하는 이유는 맨 앞에 추가하는 작업이 많기때문. ArrayList를 사용하게 되면 성능 떨어짐.

    public void save(String expression) {
        history.addFirst(expression); // 최신내역을 항상 맨 앞에 추가
        removeOldestIfExceedsMaxSize();
    }

    private void removeOldestIfExceedsMaxSize() {
        if (history.size() > MAX_SIZE) {
            history.removeLast(); // MAX_SIZE 초과시 가장 오래된 내역 삭제
        }
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history); // 외부에서 수정하지 못하도록 방어적 복사
    }
}
