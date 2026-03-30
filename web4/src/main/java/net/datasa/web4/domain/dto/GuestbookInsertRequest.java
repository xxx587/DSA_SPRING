package net.datasa.web4.domain.dto;


import lombok.Data;
import net.datasa.web4.domain.entity.GuestbookEntity;

import java.time.LocalDateTime;

@Data
public class GuestbookInsertRequest {
	String name;
	String password;
	String message;
}
