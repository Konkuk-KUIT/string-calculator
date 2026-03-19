package calculator.domain;

public class InputString {
    private final String value;

    public InputString(String input) {
        this.value = input;
    }

    public boolean isEmpty() {
        return value == null || value.isBlank();
    }

    public String getValue() {
        return value;
    }
}
