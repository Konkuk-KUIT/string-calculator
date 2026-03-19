package calculator;

import java.util.ArrayList;
import java.util.List;

public class InputSeparator {

    private final List<Character> separators;

    public InputSeparator() {
        this.separators = new ArrayList<>() {};
        separators.add(',');
        separators.add(':');
    }

    public String[] extractNumbers(String input) {
        StringBuilder separatorRegex = new StringBuilder("[");
        for(char c : separators) {
            if("\\^[]-".indexOf(c) != -1) separatorRegex.append("\\");
            separatorRegex.append(c);
        }
        separatorRegex.append("]");

        String regex = separatorRegex.toString();
        return input.split(regex);
    }

    public void addSeparator(String symbol) {
        // index 기반으로 커스텀 구분자인지 확인하고 맞으면 추가하고 index 갱신하기
        String newSeparator = symbol.replaceAll("/", "");
        newSeparator = newSeparator.replaceAll("\\s", "");
        if(newSeparator.length() == 1)
            separators.add(newSeparator.charAt(0));
    }
}
