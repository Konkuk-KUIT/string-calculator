package calculator;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * 힌트: 연산 이력을 관리하는 클래스.
 * 일급 컬렉션으로 구현해볼 것.
 * 반드시 이 클래스를 사용할 필요는 없다. 자유롭게 설계할 것.
 */
public class CalculationHistory {

	private static final int MAX_SIZE = 10;
	private final Deque<String> histories = new ArrayDeque<>();

	public void add(String input, double result) {
		histories.addLast("입력: " + input + " => 결과: " + result);
		removeOldestIfOverflow();
	}

	public List<String> getRecentFirst() {
		List<String> ordered = new ArrayList<>(histories);
		java.util.Collections.reverse(ordered);
		return ordered;
	}

	private void removeOldestIfOverflow() {
		if (histories.size() <= MAX_SIZE) {
			return;
		}
		histories.removeFirst();
	}
}
