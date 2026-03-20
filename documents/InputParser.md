# InputParser 구현 설명

## 책임
- 원본 입력 문자열을 구조화된 데이터로 변환한다.
- 연산자 정보(op=...|)를 추출한다.
- 구분자 규칙(기본/커스텀)을 추출한다.
- 숫자 토큰을 파싱하고 유효성을 검증한다.

## 파싱 순서 (parse)
1. extractOperation으로 연산자를 결정한다.
2. stripOperationPrefix로 연산자 접두어를 제거한다.
3. extractDelimiterRegex로 구분자 정규식을 결정한다.
4. stripCustomDelimiterPrefix로 커스텀 구분자 접두어를 제거한다.
5. parseNumbers로 숫자 목록을 만든다.
6. ParsedInput(operationType, numbers)를 반환한다.

## 지원 형식
- 기본 구분자: 쉼표 또는 콜론, 정규식 ,|:.
- 커스텀 구분자: //<delimiter>\n<number...>.
- 연산자 접두어: op=<symbol>|... .

## 검증 규칙
- 연산자 형식이 잘못되면 IllegalArgumentException("지원하지 않는 연산자입니다")를 던진다.
- 커스텀 구분자 구간에 줄바꿈이 없으면 IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다")를 던진다.
- 숫자가 아닌 토큰이 있으면 IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다")를 던진다.
- 음수가 있으면 IllegalArgumentException("음수는 입력할 수 없습니다")를 던진다.

## 출력 타입
- 불변 레코드 ParsedInput(OperationType operationType, List<Double> numbers)를 사용한다.
