package calculator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 * 힌트: 연산 이력을 관리하는 클래스.
 * 일급 컬렉션으로 구현해볼 것.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class CalculationHistory {
    private final List<String> history = new ArrayList<>();

    public void add(String input, double result) {
        if (history.size() >= 10) {
            history.remove(0); // 오래된 것 삭제
        }
        history.add(String.format("입력: %s, 결과: %.1f", input, result));
    }

    public List<String> findAll() {
        List<String> copy = new ArrayList<>(history);
        Collections.reverse(copy); // 최근순
        return copy;
    }
}
