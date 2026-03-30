package net.datasa.web2.domain;

import lombok.Setter;
import lombok.ToString;

@ToString
@Setter
public class User {
	String id;
	String password;
	String name;
	String email;
	boolean isActive;
	String createdAt;
}
