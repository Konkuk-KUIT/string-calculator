package calculator;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 힌트: 연산 이력을 관리하는 클래스.
 * 일급 컬렉션으로 구현해볼 것.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class CalculationHistory {

    private final Map<Integer, String> history;

    public CalculationHistory(Map<Integer, String> history) {
        this.history = history;
    }

    public CalculationHistory record(String instruction, double calculationResult) {
        instruction += "," + calculationResult;
        if(!history.isEmpty()) {
            Map<Integer, String> newHistory = history.entrySet().stream()
                    .collect(Collectors.toMap(
                            entry -> entry.getKey() + 1,
                            Map.Entry::getValue
                    ));
            newHistory.put(0, instruction);
            if(newHistory.size() > 10) newHistory.remove(10);
            return new CalculationHistory(newHistory);
        }
        history.put(0, instruction);
        return this;
    }

    public List<String> getValues() {
        return new ArrayList<>(history.values());
    }

}
