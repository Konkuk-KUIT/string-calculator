# StringCalculator 구현 설명

## 책임
- 계산기의 전체 흐름만 조율한다.
- 파싱은 InputParser에 위임한다.
- 실제 연산은 OperationType에 위임한다.
- 이력 저장은 CalculationHistory에 위임한다.

## 주요 흐름 (calculate)
1. 입력값이 null 또는 공백이면 0을 반환하고 이력에 저장한다.
2. inputParser.parse(input)으로 입력을 파싱한다.
3. parsedInput.operationType().calculate(parsedInput.numbers())로 연산을 수행한다.
4. 결과를 소수점 첫째 자리까지 반올림한다.
5. (input, result)를 이력에 저장한 뒤 결과를 반환한다.

## 설계 포인트
- 비즈니스 흐름 제어를 한 곳에 모아 관리한다.
- 파싱/연산 로직을 직접 구현하지 않아 단일 책임을 유지한다.
- getHistory()를 통해 최근 연산 이력을 조회할 수 있다.
