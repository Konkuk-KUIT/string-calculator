# CalculationHistory 구현 설명

## 책임
- 연산 이력을 전담하는 값 객체 역할을 한다.
- 입력 순서와 최대 개수 제한을 관리한다.
- 최근 이력이 먼저 보이도록 조회 결과를 제공한다.

## 내부 구조
- ArrayDeque 기반의 Deque<String>를 사용한다.
- 최대 저장 개수는 MAX_SIZE = 10이다.

## 핵심 메서드
- add(String input, double result)
  - 입력: <input> => 결과: <result> 형식으로 이력을 뒤에 추가한다.
  - 용량 초과 여부를 확인하는 로직을 호출한다.

- removeOldestIfOverflow()
  - 저장 개수가 10개를 초과하면 가장 오래된 이력(removeFirst)을 제거한다.

- getRecentFirst()
  - 덱을 리스트로 복사한 뒤 역순으로 뒤집어 최신순 목록을 만든다.

## 설계 포인트
- 이력 포맷/용량/정렬 정책을 한 클래스에 캡슐화했다.
- StringCalculator는 흐름 조율에만 집중할 수 있다.
