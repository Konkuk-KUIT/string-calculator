package calculator.processor;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CustomDelimiterProcessor implements DelimiterProcessor {

    private static final Pattern CUSTOM_PATTERN = Pattern.compile("^//(.)(\n|\\\\n)");

    @Override
    public void extractTo(String input, Set<String> delimiterPool) {
        if (input == null) return;

        Matcher matcher = CUSTOM_PATTERN.matcher(input);
        if (matcher.find()) {
            delimiterPool.add(matcher.group(1));
        }
    }

    @Override
    public String strip(String input) {
        if (input == null) return "";

        Matcher matcher = CUSTOM_PATTERN.matcher(input);
        return matcher.replaceFirst("");
    }
}