package net.datasa.web3.domain.dto;

import lombok.Data;
import net.datasa.web3.domain.entity.Person;


// 조회결과를 담을 객체
@Data
public class PersonResponse {
	private String id;
	private String name;
	private int age;
	
	//entity >> response dto
	public static PersonResponse fromEntity(Person entity) {
		PersonResponse response = new PersonResponse();
		response.setId(entity.getId());
		response.setName(entity.getName());
		response.setAge(entity.getAge());
		return response;
	}
}
