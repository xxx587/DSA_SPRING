package net.datasa.web3.domain.dto;

import lombok.Data;
import net.datasa.web3.domain.entity.Person;

@Data
public class PersonRequest {
	private String id;
	private String name;
	private int age;
	
	public Person toEntity() {
		return new Person(
				this.getId(),
				this.getName(),
				this.getAge()
		);
	}
}
