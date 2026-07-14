# jpa-study
JPA 학습 기록 (Spring Boot + Spring Data JPA + H2)

## 실행 방법

```bash
./gradlew bootRun
```

H2 콘솔: `http://localhost:8080/h2-console` (application.yml에서 설정 확인)

## 커리큘럼

TODO 앱(할 일 + 카테고리)을 만들면서 JPA 핵심 개념을 익힌다.

| 챕터 | 주제 | 상태 |
|------|------|------|
| ch01 | 엔티티 매핑 (@Entity, @Id, 컬럼 매핑) | ⬜ |
| ch02 | Spring Data JPA Repository, 기본 CRUD | ⬜ |
| ch03 | 연관관계 매핑 (@OneToMany/@ManyToOne) | ⬜ |
| ch04 | 영속성 컨텍스트 (1차 캐시, 더티 체킹) | ⬜ |
| ch05 | JPQL, Query Method | ⬜ |
| ch06 | N+1 문제와 fetch join | ⬜ |

## 구조

```
src/main/java/com/example/jpastudy/
├── JpastudyApplication.java
├── entity/
├── repository/
└── ...
```

## 커밋 컨벤션

- `feat: Todo 엔티티 매핑`
- `docs: 커리큘럼 정리`

실습 단위(개념 하나)마다 커밋.