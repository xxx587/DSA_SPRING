package net.datasa.web3.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * people 테이블과 매핑되는 클래스
 * */

@Data
@Entity // JPA가 관리하는 엔티티 객체로 등록
@Table(name = "people") // TableName(규칙에 맞게 써주면 클래스 이름에 맞게 자동 매핑이 되기도 함(그래도 이름은 써주자) >> DB실제 테이블명을 지정
@AllArgsConstructor
@NoArgsConstructor
public class Person {
	// 컬럼의 세부설정을 위한 어노테이션
	@Id // PrimaryKey라고 지정 > 기본키 지정을 위한 어노테이션
	// name = "컬럼명", nullable, length, unique등 설정할 수 있음
	@Column(name = "id", nullable = false, length = 30)  // 이름이 같으면 자동으로 매핑이 됨 >> 프로퍼티가 validate인 경우 name은 매핑을 하지만 nullable, length는 적용이 안됨(update의 경우는 가능)
	private  String id; // varchar(30) not null
	@Column(name = "name")
	private String name; // varchar(50)
	@Column(name = "age")
	private Integer age;
	
}
