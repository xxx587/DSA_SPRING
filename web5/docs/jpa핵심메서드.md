# **Spring Data JPA에서 `JpaRepository<T, ID>` 상속 시 기본으로 제공되는 모든 핵심 메서드 목록**
"리포지토리 만들자마자 즉시 사용할 수 있는 기능"

---

# ✅ **1. 조회(READ) 메서드**

### **단건 조회**

| 메서드                           | 설명                      |
| ----------------------------- | ----------------------- |
| `Optional<T> findById(ID id)` | PK로 조회                  |


### **전체 조회**

| 메서드                                  | 설명       |
| ------------------------------------ | -------- |
| `List<T> findAll()`                  | 전체 조회    |
| `List<T> findAll(Sort sort)`         | 정렬 적용    |
| `Page<T> findAll(Pageable pageable)` | 페이징 + 정렬 |

---

# ✅ **2. 저장(CREATE/UPDATE) 메서드**

| 메서드                                     | 설명            |
| --------------------------------------- | ------------- |
| `T save(T entity)`                      | 신규 저장 또는 업데이트 |
| `List<T> saveAll(Iterable<T> entities)` | 여러 개 저장       |

---

# ✅ **3. 삭제(DELETE) 메서드**

| 메서드                                              | 설명             |
| ------------------------------------------------ | -------------- |
| `void deleteById(ID id)`                         | ID로 삭제         |
| `void delete(T entity)`                          | 엔티티 삭제         |
| `void deleteAll(Iterable<? extends T> entities)` | 여러 개 삭제        |
| `void deleteAll()`                               | 전체 삭제          |


---

# ✅ **4. 카운트 / 존재 여부 확인**

| 메서드                         | 설명       |
| --------------------------- | -------- |
| `long count()`              | 전체 개수    |
| `boolean existsById(ID id)` | PK 존재 여부 |

---


# ✅ **5. Sort / Pageable 사용 가능한 findAll 변형**

| 메서드                                                      | 설명               |
| -------------------------------------------------------- | ---------------- |
| `List<T> findAllById(Iterable<ID> ids)`                  | 여러 id 조회         |
| `List<T> findAll(Example<S> example)`                    | Query by Example |
| `List<T> findAll(Example<S> example, Sort sort)`         | 예제 + 정렬          |
| `Page<T> findAll(Example<S> example, Pageable pageable)` | 예제 + 페이징         |

---

# 🔥 **정리: 기본 제공 메서드만으로도 가능한 기능**

* 단건 조회 / 전체 조회
* 정렬 / 페이징
* 존재 여부 확인
* 카운트
* 저장 / 수정
* 삭제 (단건/다건/전체)
* 프록시로 가져오기(getReferenceById)
