package net.datasa.web2.domain;

import lombok.*;

//@Getter
//@Setter
//@ToString
//@EqualsAndHashCode
@Data	// 위 네개의 어노테이션 축약
@AllArgsConstructor
@NoArgsConstructor
// @RequiredArgsConstructor final 또는 @NonNull 필드를 인자목록에 포함하는 생성자 자동생성
@Builder
public class Person {
	String name;
	int age;
	String gender;
}
