package calculator.parser;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringSplitter {
    public List<String> split(String target, Set<String> delimiters) {
        if (target.isEmpty()) return List.of();

        // 구분자들을 |로 연결하고 특수문자 처리를 위해 quote 적용
        String regex = delimiters.stream()
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));

        return Arrays.stream(target.split(regex))
                .filter(s -> !s.isBlank())
                .collect(Collectors.toList());
    }
}