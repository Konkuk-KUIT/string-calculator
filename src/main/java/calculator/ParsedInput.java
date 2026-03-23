package calculator;
// 파서가 문자열을 분석한 뒤, "어떤 연산을 할지"와 "어떤 숫자들인지"를
// 한 번에 담아서 전달하는 바구니(DTO) 역할
public class ParsedInput {
    private final OperationType operationType;
    private final Numbers numbers;

    public ParsedInput(OperationType operationType, Numbers numbers) {
        this.operationType = operationType;
        this.numbers = numbers;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public Numbers getNumbers(){
        return numbers;
    }
}
