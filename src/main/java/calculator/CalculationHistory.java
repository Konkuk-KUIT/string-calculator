package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * 힌트: 연산 이력을 관리하는 클래스.
 * 일급 컬렉션으로 구현해볼 것.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class CalculationHistory {
    List<String> calculateResult = new ArrayList<>();

    public void addResult(String input) {
        if(calculateResult.size() >= 10) calculateResult.removeLast();
        calculateResult.addFirst(input);
    }

    public List<String> viewResult() {
        return calculateResult;
    }
}
