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

    private List<String> history;

    public CalculationHistory() {
        this.history = new ArrayList<>();
    }

    public void addHistory(String input){
        if(history.size() >= 10){
            history.remove(9);
        }

        history.add(0,input);
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }


}
