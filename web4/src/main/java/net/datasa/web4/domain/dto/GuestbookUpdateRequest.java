package net.datasa.web4.domain.dto;


import lombok.Data;

@Data
public class GuestbookUpdateRequest {
	int num;
	String name;
	String password;
	String message;
}
