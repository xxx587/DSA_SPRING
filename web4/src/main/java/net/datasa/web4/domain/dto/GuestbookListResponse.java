package net.datasa.web4.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class GuestbookListResponse {
	int num;
	String name;
	String password;
	String message;
	LocalDateTime inputdate;
}
