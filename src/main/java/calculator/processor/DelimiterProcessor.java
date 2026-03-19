package calculator.processor;

import java.util.Set;

public interface DelimiterProcessor extends Stripper {
    // 찾은 구분자를 Set에 추가하는 기능을 가집니다.
    void extractTo(String input, Set<String> delimiterPool);
}
