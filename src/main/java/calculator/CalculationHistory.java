package calculator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

/**
 * 힌트: 연산 이력을 관리하는 클래스.
 * 일급 컬렉션으로 구현해볼 것.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */

// 일급 컬렉션으로 구현
public class CalculationHistory {
    private static final int MAX_HISTORY_SIZE = 10;
    private final List<String> records = new ArrayList<>();

    // 10개 이상 -> 가장 오래된 이력 삭제
    public void add(String input, double result) {
        removeOldestIfFull();
        records.add(formatRecord(input, result));
    }

    // 저장된 이력을 최근순으로 반환
    public List<String> getHistory() {
        return IntStream.iterate(records.size() - 1, i -> i >= 0, i -> i - 1)
                .mapToObj(records::get)
                .toList();
    }

    private void removeOldestIfFull() {
        if (records.size() >= MAX_HISTORY_SIZE) {
            records.remove(0);
        }
    }

    private String formatRecord(String input, double result) {
        // 결과가 정수면 소수점 제거, 소수면 첫째 자리까지 표시
        String formattedResult = (result == (long) result)
                ? String.format("%d", (long) result)
                : String.format("%.1f", result);

        return String.format("%s = %s", input, formattedResult);
    }
}