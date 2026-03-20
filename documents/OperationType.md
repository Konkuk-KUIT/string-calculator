# OperationType 구현 설명

## 책임
- 지원하는 연산자를 enum 상수로 정의한다.
- 연산자 기호를 실제 실행 가능한 이항 연산에 매핑한다.
- 파싱된 숫자 목록에 대해 reduce 기반 계산을 수행한다.

## 지원 연산자
- ADD (+)
- SUBTRACT (-)
- MULTIPLY (*)
- DIVIDE (/)

각 enum 상수는 다음 정보를 가진다.
- symbol: 연산자 문자
- operator: DoubleBinaryOperator 람다

## 핵심 메서드
- fromSymbol(char symbol)
  - 기호에 맞는 enum 상수를 찾는다.
  - 지원하지 않는 기호면 IllegalArgumentException("지원하지 않는 연산자입니다")를 던진다.

- calculate(List<Double> numbers)
  - 입력이 비어 있으면 0을 반환한다.
  - 첫 번째 숫자를 시작값으로 stream reduce를 수행한다.
  - 뺄셈/나눗셈도 왼쪽에서 오른쪽 순서를 그대로 유지한다.

- divide(double left, double right)
  - 0으로 나누는 경우를 방어한다.
  - 나누는 수가 0이면 IllegalArgumentException("0으로 나눌 수 없습니다")를 던진다.

## 설계 포인트
- 연산자별 로직을 enum 상수 내부에 캡슐화했다.
- 조율 클래스에서 분기 로직을 줄여 코드가 단순해진다.
