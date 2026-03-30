package net.datasa.web5.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReplyWriteRequest {
	private String contents;
}
